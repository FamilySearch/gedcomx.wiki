Canonical Java Code
-------------------

As specified on [[the community page|Community]], the GEDCOM X data models, schemas,
and interfaces are defined in [[Java|http://en.wikipedia.org/wiki/Java_%28programming_language%29]].
Access to these definitions is through GitHub at [[FamilySearch/gedcomx|https://github.com/FamilySearch/gedcomx]].

These Java libraries are built and published by [[CloudBees|http://cloudbees.com/]] using
[[Maven|http://maven.apache.org/]]. The official Maven repositories are also hosted by
[[CloudBees|http://cloudbees.com/]] ([[release|https://repository-gedcom.forge.cloudbees.com/release/]],
[[snapshot|https://repository-gedcom.forge.cloudbees.com/snapshot/]]). The
[[JavaDocs|http://en.wikipedia.org/wiki/Javadoc]] for the Java API are published to
[[the static site|http://www.gedcomx.org/java/apidocs]].

Generated Libraries
-------------------

There are a set of libraries available for download that will allow you to produce and consume
GEDCOM X on a variety of different platforms. The functionality of the generated libraries is
limited to defining the base GEDCOM X data structures (classes, structs, etc.) and providing
a way to serialize and deserialize the structures to/from XML or JSON.

Note that since these libraries are generated from source code, they are in a somewhat raw form.
Also note that the generated libraries each span the entire set of [[GEDCOM X data models|Data Models]]--work still
needs to be done to limit the scope of the libraries to a per-model basis.

<div class="get-started column span-20 first last">
  <a href="http://www.gedcomx.org/model/code.html">Get started...</a>
</div>

Managed Libraries
-----------------

We anticipate there will soon be a set of open-source projects that will build on top
of the generated libraries and provide additional functionality for things such as invoking
remote operations and writing/reading the GEDCOM X file format.

For now, there's only one:

Project|Description
-------|-----------
[gedcomx-fileformat-java](https://github.com/FamilySearch/gedcomx-fileformat-java)|Java library for writing and reading the [[GEDCOM X File Format|File Format]].