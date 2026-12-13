## A1 — Compiles
Run: javac *.java, then java Main
Should see: no errors, program starts

## S1 — Custom exception
Check the code: a class extends Exception, it's thrown with throw new, and it's in a catch block

## S2 — No broad catches
Search the code (Ctrl + Shift + F) for "catch (Exception" and "catch (Throwable"
Should find: nothing