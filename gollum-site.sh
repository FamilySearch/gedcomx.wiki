#!/bin/sh
mkdir -p $1
mkdir -p $2
gem install rdiscount creole org-ruby RedCloth wikicloth gollum gollum-site -i $1 --no-rdoc --no-ri
export GEM_HOME=$1
$1/bin/gollum-site --output_path $2 --base_path "./" generate