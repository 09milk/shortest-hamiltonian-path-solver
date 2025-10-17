#!/bin/bash
set -e

pushd `dirname "$0"` > /dev/null

COMPILE_CLASS_PATH="../src/main/java:../src"

if [[ "$OSTYPE" == "msys" ]] || [[ "$OSTYPE" == "cygwin" ]] ; then
    COMPILE_CLASS_PATH=${COMPILE_CLASS_PATH/:/;}
fi

if [[ $# -eq 0 ]] ; then
    classes=All
else
    classes=$@
fi

echo "Compile..."
rm -rf ../target
for class in $classes ; do
    javac \
        -cp $COMPILE_CLASS_PATH \
        -d ../target \
        ../src/test/${class}Test.java
done


echo "Running unit test: $classes"
for class in $classes ; do
    java -cp "../target" test.${class}Test
done

popd > /dev/null
