#!/bin/sh
mkdir -p $1
mkdir -p $2
gem install redcarpet -v 1.17.2 -i $1 --no-rdoc --no-ri
gem install rdiscount -v 1.6.8 -i $1 --no-rdoc --no-ri
gem install creole -v 0.4.2 -i $1 --no-rdoc --no-ri
gem install org-ruby -v 0.6.0 -i $1 --no-rdoc --no-ri
gem install RedCloth -v 4.2.8 -i $1 --no-rdoc --no-ri
gem install wikicloth -v 0.7.1 -i $1 --no-rdoc --no-ri
gem install gollum -v 1.3.1 -i $1 --no-rdoc --no-ri
gem install gollum-site -v 0.1.10 -i $1 --no-rdoc --no-ri
export GEM_HOME=$1
$1/bin/gollum-site --output_path $2 --base_path "./" generate
