class Solution {
    public int characterReplacement(String s, int k) {
        // An array to keep track of how many times each letter (A-Z) appears in our current window.
        // index 0 is 'A', index 1 is 'B', ... index 25 is 'Z'.
        int freq[] = new int [26];
        
        // Keeps track of the highest frequency of a SINGLE letter we have ever seen in any window so far.
        // This is a "historical record" and it NEVER goes down.
        int maxfreq = 0;
        
        // The biggest valid window we have found.
        int maxwindow = 0;

        // Left pointer: marks the start of our window.
        int left = 0; 
        // Right pointer: marks the end of our window (explorer).
        int right = 0;
        
        // Loop through the string. (Note: 'i' and 'right' do the exact same thing here).
        for(int i = 0; i < s.length(); i++) {

            // 1. Add the character at 'right' into our window.
            // 'A' - 'A' = 0, 'B' - 'A' = 1, etc.
            freq[s.charAt(right) - 'A']++;

            // 2. Did this new character break our record for "most frequent letter"?
            // Example: If 'A' now appears 3 times, and the old record was 2, update it to 3.
            maxfreq = Math.max(maxfreq, freq[s.charAt(right) - 'A']);

            // 3. Calculate the total number of characters in the current window.
            int window = right - left + 1;

            // 4. THE CORE LOGIC: Are we over budget?
            // (Total characters) - (Most frequent letter) = Number of "wrong" letters.
            // If the "wrong" letters are MORE than k, the window is invalid.
            if (window - maxfreq > k) {
                // We need to kick out the character on the far left to fix the window.
                freq[s.charAt(left) - 'A']--;
                // Move the left pointer forward.
                left++;
            }

            // 5. Recalculate the window size (it will either be the same size as before, or +1).
            // Because we only moved 'left' by 1, the window doesn't actually "shrink", it just "slides".
            window = right - left + 1;
            
            // 6. Update our record for the biggest window we've ever seen.
            maxwindow = Math.max(window, maxwindow);
            
            // 7. Move the explorer forward.
            right++;
        }
        
        // Return the biggest window.
        return maxwindow;
    }
}

// ==============================================================================
// THE LOGIC IN STUPID SIMPLE WORDS:
// ==============================================================================

// Imagine you are looking at a line of colored blocks (the string). 
// You want to find the longest line of blocks you can make all the SAME color.
// You have 'k' magic paints (k=2 means you can repaint 2 blocks).

// You use a "Window" to look at a group of blocks at a time.
// You move the RIGHT side of the window forward to include new blocks.
// You count how many blocks of each color you see inside the window.

// Let's say your window has 5 blocks. 
// The most popular color in that window appears 4 times (maxfreq = 4).
// That means there is 1 block that is the wrong color.
// (Window size 5 - Most popular color 4 = 1 wrong block).

// If the number of wrong blocks is LESS THAN OR EQUAL TO your magic paints (k), 
// then the window is VALID. You record its size. If it's the biggest you've seen, save it!

// If the number of wrong blocks is GREATER THAN your magic paints (k), the window is INVALID.
// You cannot paint all the wrong blocks. 
// To fix this, you KICK OUT the oldest block on the LEFT side of the window, and move the LEFT edge forward.
// Then you immediately move the RIGHT edge forward again.

// THE MAGIC TRICK: Because you move Left by 1 and Right by 1, the window NEVER SHRINKS. 
// It just slides forward. You don't care about smaller windows; you only care about finding a BIGGER one.
// So you just drag this box across the whole string and return the biggest size it ever reached.