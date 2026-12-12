# Tasks — Exceptional Restaurants

- [ ] A1 — Every file compiles, and the program starts from Main.
- [ ] R1 — A normal order still works: the menu comes from the text file, repeat add-ons show as 2x or 1x, the total and change are right, and the receipt gets saved to receipts.txt. Keep the Restaurant parent class and its two child classes.
- [ ] E1 — If the customer types letters instead of a number, at any question, show an error message and ask the same question again. Don't get stuck in a loop. LEAVE THE MESSAGE TEXT TO ME: use "Error: TODO" as a placeholder and put a // TODO: I write the messages comment above them.
- [ ] E2 — If the customer types a number that isn't on the menu (like 3, 99, 5, or -1), show an error message and ask again. Every bad answer gets its own message. LEAVE THE MESSAGE TEXT TO ME: same placeholder as E1.
- [ ] E3 — If the customer doesn't pay enough, use my own exception to print an error showing how much more they owe, then ask for the full amount again. Paying the exact total (like $17.24) must be accepted, and change should never show $-0.00.
- [ ] E4 — If a menu file is missing, print an error message and end the program without crashing.
- [ ] S1 — Make my own exception class for not paying enough. Throw it in the payment code and catch it where the cash is collected.
- [ ] S2 — Never catch the general Exception or Throwable, only specific ones, and never print a stack trace.
- [ ] DOCS — Every method gets a proper Javadoc comment saying what it does, what goes in, and what comes out.
- [ ] MAIN — main should only call other methods and do no work itself.
- [ ] RULE — Every error message must include the word "Error" or "Invalid".