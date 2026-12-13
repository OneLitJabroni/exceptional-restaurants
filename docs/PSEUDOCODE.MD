# Pseudocode — Exceptional Restaurants

## Main
1. [ask user which restaurant 1 or 2] → if letters: catch [exception], print Error, ask again
        → if not 1 or 2: print Error, ask again
2. [load the menu] → if file missing: catch [exception], print Error, end program
3. [show menu, ask for base item] → throw away bad input print error ask again
4. [ask for add-ons until 0] → throw away bad input print error ask again
5. [show total, ask for cash] → throw away bad input print error ask again
        → [call payment method] → if too little: catch [your exception], print how much is owed, ask again
6. [print receipt and save to receipts.txt]

## Restaurant — payment method
- if [cash + 0.005 < total]: throw new [your exception] with [the amount owed]
- otherwise: [accept payment]

## InsufficientPaymentException
- extends exception
- holds the amount still owed (a double), so the catch can print it like $6.74