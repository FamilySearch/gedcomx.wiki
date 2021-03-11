#!/bin/sh
mkdir -p $1
mkdir -p $2
gem install jekyll -i $1 --no-document -f
gem install jekyll-feed -i $1 --no-document -f
export GEM_HOME=$1
$1/bin/jekyll build --destination $2
