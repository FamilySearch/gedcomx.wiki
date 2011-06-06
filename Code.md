Generated Libraries
-------------------

There are a set of libraries available for download that will allow you to produce and consume
GEDCOM X on a variety of different platforms. The functionality of the generated libraries is
limited to defining the base GEDCOM X data structures (classes, structs, etc.) and providing
a way to serialize and deserialize the structures to/from XML or JSON.

Note that since these libraries are generated from source code, they are in a somewhat raw form.
Also note that the generated libraries each span the entire GEDCOM X profile suite--work still
needs to be done to limit the scope of the libraries down onto a per-profile basis.

<div class="get-started column span-20 first last">
  <a href="namespaces/code.html">Get started...</a>
</div>

Managed Libraries
-----------------

We anticipate there will soon be a set of open-source github projects that will build on top
of the generated libraries and provide additional functionality for things such as invoking
remote operations and writing/reading the GEDCOM X file format.