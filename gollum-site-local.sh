#!/bin/sh
#this script assumes gollum-site is installed locally.
mkdir -p $2
gollum-site --output_path $2 --base_path "./" --working generate