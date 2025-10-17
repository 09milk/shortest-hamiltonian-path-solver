#!/bin/bash
set -e

pushd `dirname "$0"` > /dev/null

JAR_NAME="shortest_hamiltonian_path_solver"

SOURCE_PATH="../src/main/java"
COMPILE_CLASS_PATH="../src/main/java"

if [[ "$OSTYPE" == "msys" ]] || [[ "$OSTYPE" == "cygwin" ]] ; then
    COMPILE_CLASS_PATH=${COMPILE_CLASS_PATH/:/;}
fi


echo "Compile..."
rm -rf ../target

find ${SOURCE_PATH} -type f -name "*.java" | xargs -I {} javac \
    -g \
    -cp $COMPILE_CLASS_PATH \
    -d ../target \
    {}

jar cf ../target/${JAR_NAME}.jar -C ../target/ .

echo "Done building jar"

popd > /dev/null
