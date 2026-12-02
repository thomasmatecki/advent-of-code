#!/bin/bash
set -e

sudo apt-get install -y \
  build-essential \
  entr \
  libssl-dev \
  libdouble-conversion-dev \
  pkg-config \
  ninja-build \
  cmake \
  zlib1g-dev \
  libffi-dev \
  libbz2-dev \
  doctest-dev \
  gcc \
  libboost-all-dev

git clone --recurse-submodules https://github.com/jank-lang/jank.git


#sudo apt update -y

#pushd /tmp && git clone https://github.com/jank-lang/jank.git
#cd jank
#cmake -B build
#cmake --build build 
#rm -rf /tmp/jank && popd
