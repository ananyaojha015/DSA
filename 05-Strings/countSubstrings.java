
/*
PROBLEM: COUNT SUBSTRINGS WITH AT MOST ONE ODD FREQUENCY

We are given a string containing characters from 'a' to 'j'.

We need to count non-empty substrings in which at most
ONE character has an odd frequency.

Examples:
"a"    -> Valid (a appears 1 time)
"ab"   -> Invalid (a and b both appear 1 time)
"aba"  -> Valid (a appears 2 times, b appears 1 time)
"aabb" -> Valid (both characters appear 2 times)


========================================================
1. BITMASK CONCEPT
========================================================

We assign one bit to each character:

a -> bit 0
b -> bit 1
c -> bit 2
d -> bit 3
...
j -> bit 9

Each bit represents the frequency parity:

0 -> Even frequency
1 -> Odd frequency

Example:
If a appears 2 times and b appears 1 time:

a -> 0 (even)
b -> 1 (odd)

Binary mask = 0010

We use an integer to store this binary mask.


========================================================
2. XOR (^) CONCEPT
========================================================

XOR truth table:

0 ^ 0 = 0
0 ^ 1 = 1
1 ^ 0 = 1
1 ^ 1 = 0

IMPORTANT:
XOR with 1 flips a bit:

0 becomes 1
1 becomes 0

Whenever a character appears, its frequency increases by 1.
Therefore, its parity changes.

Even -> Odd
Odd  -> Even

So we flip its bit using XOR.


========================================================
3. WHAT DOES 1 << bit MEAN?
========================================================

<< is the LEFT SHIFT operator.

1 << 0 = 0001 = 1
1 << 1 = 0010 = 2
1 << 2 = 0100 = 4
1 << 3 = 1000 = 8

It creates a number with only the required bit set to 1.

Example:
For character 'c':

bit = 'c' - 'a' = 2

1 << bit = 1 << 2 = 0100

This represents the bit belonging to character c.


========================================================
4. HOW DO WE UPDATE THE MASK?
========================================================

Consider string = "aba"

Initially:
mask = 0000

After 'a':

  0000
^ 0001
------
  0001 = 1

After 'b':

  0001
^ 0010
------
  0011 = 3

After 'a' again:

  0011
^ 0001
------
  0010 = 2

Final table:

Processed string     Binary mask     Decimal mask

Empty                0000            0
a                    0001            1
ab                   0011            3
aba                  0010            2

WHY DOES a DISAPPEAR AFTER "aba"?

Because a appears twice.
Its frequency is even, so its bit becomes 0.

The final mask 0010 means:
a -> Even
b -> Odd


========================================================
5. PREFIX MASK CONCEPT
========================================================

A prefix mask stores the parity of character frequencies
from the beginning of the string up to a particular position.

For "aba":

Prefix position    Processed string    Mask

P0                 Empty               0
P1                 a                   1
P2                 ab                  3
P3                 aba                 2

The mask of a substring is:

substringMask = previousPrefixMask ^ currentPrefixMask

WHY?

XOR cancels the characters that appeared in both prefixes.
Only the characters belonging to the substring remain.


========================================================
6. WHEN IS A SUBSTRING VALID?
========================================================

We need at most ONE character with odd frequency.

In binary, this means:

Case 1:
Substring mask has ZERO set bits.
All character frequencies are even.

Case 2:
Substring mask has EXACTLY ONE set bit.
Only one character has an odd frequency.

Therefore, for every current mask, we check:

CASE 1: Previous mask is SAME as current mask.

currentMask ^ previousMask = 0

Code:
ans += map.getOrDefault(mask, 0L);


CASE 2: Previous mask differs by EXACTLY ONE bit.

We try flipping each of the 10 bits.

Code:

for(int j = 0; j < 10; j++) {
    int newMask = mask ^ (1 << j);
    ans += map.getOrDefault(newMask, 0L);
}

Why 10 iterations?

Because there are 10 possible characters:
a, b, c, d, e, f, g, h, i, j.

Any one of these characters could be the only character
having an odd frequency.


========================================================
7. WHY HASHMAP?
========================================================

HashMap<Integer, Long> map

KEY   = Previously seen prefix mask
VALUE = Number of times that mask appeared

Example:

map = {
    0 : 3,
    1 : 2,
    3 : 1
}

This means:
Mask 0 appeared 3 times.
Mask 1 appeared 2 times.
Mask 3 appeared 1 time.

WHY STORE FREQUENCY?

Because the same mask can appear at multiple prefix positions.

Every matching previous prefix position creates a
different substring ending at the current index.

So we need the frequency, not just whether the mask exists.


========================================================
8. WHY map.put(0, 1L)?
========================================================

Initially, before processing the string, the prefix is empty.

Its mask is 0.

We store:

map.put(0, 1L);

This helps us count substrings starting from index 0.

Example:
For string "a":

Current mask = 1
Previous mask = 0

1 ^ 0 = 1

Exactly one bit is set, so "a" is valid.

Without the initial entry, we would miss it.


========================================================
9. WHY UPDATE HASHMAP AT THE END?
========================================================

We update the map only after checking valid previous masks.

This ensures we compare the current prefix only with
EARLIER prefix positions.

Otherwise, we could compare the current prefix with itself
and accidentally count an empty substring.

Code:

map.put(mask, map.getOrDefault(mask, 0L) + 1);


========================================================
10. COMPLETE DRY RUN: "aba"
========================================================

String = "aba"

Initially:

mask = 0
ans = 0
map = {0:1}


INDEX 0: CHARACTER 'a'

bit = 'a' - 'a' = 0

mask = 0 ^ (1 << 0)
     = 1

Same mask:
Look for mask 1 -> frequency 0

One-bit different:
Look for mask 0 -> frequency 1

ans = 0 + 1 = 1

Matching previous prefix = P0 (empty)

Substring = "a"

Update map:
{0:1, 1:1}


INDEX 1: CHARACTER 'b'

bit = 'b' - 'a' = 1

mask = 1 ^ (1 << 1)
     = 3

Same mask:
Look for mask 3 -> frequency 0

One-bit different:
Look for mask 1 -> frequency 1

ans = 1 + 1 = 2

Matching previous prefix = P1 ("a")

Substring = "b"

Update map:
{0:1, 1:1, 3:1}


INDEX 2: CHARACTER 'a'

bit = 'a' - 'a' = 0

mask = 3 ^ (1 << 0)
     = 2

Same mask:
Look for mask 2 -> frequency 0

One-bit different:
Flip bit 0 -> mask 3 -> frequency 1
Flip bit 1 -> mask 0 -> frequency 1

ans = 2 + 1 + 1 = 4

Two matching previous prefixes:

Previous prefix P2 ("ab"):
Substring = "a"

Previous prefix P0 (empty):
Substring = "aba"

Update map:
{0:1, 1:1, 3:1, 2:1}


FINAL VALID SUBSTRINGS:

1. "a"   (index 0 to 0)
2. "b"   (index 1 to 1)
3. "a"   (index 2 to 2)
4. "aba" (index 0 to 2)

Answer = 4


IMPORTANT:
The HashMap does NOT store actual substrings.
It stores prefix masks and their frequencies.

Each matching previous prefix tells us where the
valid substring starts.

The current index tells us where it ends.


========================================================
11. TIME AND SPACE COMPLEXITY
========================================================

Let n = length of string.

TIME COMPLEXITY:

We traverse the string once.
For every character, we check 10 possible bits.

O(10 * n) = O(n)

SPACE COMPLEXITY:

There are 10 bits.

Number of possible masks = 2^10 = 1024

Therefore, auxiliary space = O(2^10) = O(1).


========================================================
12. COMPLETE JAVA SOLUTION
========================================================
*/

import java.util.*;

class Solution {
    public long countSubstrings(String s) {

        // Stores prefix mask and its frequency
        HashMap<Integer, Long> map = new HashMap<>();

        // Initially all characters have even frequency
        int mask = 0;

        // Stores total valid substrings
        long ans = 0;

        // Empty prefix has mask 0
        map.put(0, 1L);

        for(int i = 0; i < s.length(); i++) {

            // Find bit position of current character
            int bit = s.charAt(i) - 'a';

            // Flip the bit of current character
            mask = mask ^ (1 << bit);

            // CASE 1:
            // Previous mask is same.
            // Substring has zero odd frequencies.
            ans += map.getOrDefault(mask, 0L);

            // CASE 2:
            // Previous mask differs by exactly one bit.
            // Substring has exactly one odd frequency.
            for(int j = 0; j < 10; j++) {

                int newMask = mask ^ (1 << j);

                ans += map.getOrDefault(newMask, 0L);
            }

            // Store current mask AFTER checking previous masks
            map.put(mask, map.getOrDefault(mask, 0L) + 1);
        }

        return ans;
    }
}

/*
========================================================
QUICK REVISION
========================================================

1. Each character gets one bit.
2. 0 = even frequency, 1 = odd frequency.
3. XOR flips a character's bit whenever it appears.
4. Same prefix masks -> zero odd frequencies.
5. Masks differing by one bit -> exactly one odd frequency.
6. HashMap stores mask frequencies.
7. Check previous masks first, then update the map.

MOST IMPORTANT LINE:

mask = mask ^ (1 << bit);

It updates the parity of the current character.
*/
