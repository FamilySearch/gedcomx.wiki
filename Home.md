Welcome to the GEDCOM X wiki pages.

These pages are used as the content of the [gedcomx.org](http://gedcomx.org) site. The site is generated
by cloning [the wiki repository](https://github.com/FamilySearch/gedcomx.wiki.git) and running
a [Maven](https://maven.apache.org/) build.

During the build, the wiki is passed through the [Jekyll](https://jekyllrb.com/) engine to generate
the static content. The static content gets included in the web application, which is deployed
using the [Google Cloud Platform](https://cloud.google.com).

To deploy the gedcomx.org site:

1. [Install Maven](https://maven.apache.org/install.html).
2. [Install Ruby](https://www.ruby-lang.org/en/documentation/installation/).
3. [Install Ruby Gems](https://rubygems.org/pages/download).
4. `git clone https://github.com/FamilySearch/gedcomx.wiki.git`
5. `cd gedcomx.wiki`
6. `mvn appengine:update`