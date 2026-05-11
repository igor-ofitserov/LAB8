@echo off
cd ..
javac -d out src/rmiArrayTask/interfaces/*.java src/rmiArrayTask/server/*.java src/rmiArrayTask/client/*.java
echo Compilation finished.
pause