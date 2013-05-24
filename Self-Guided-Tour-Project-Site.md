Next Stop: Project Site
-----------------------

The project site is the next stop on our tour. The project site is at [gedcomx.org](http://www.gedcomx.org).

One of the first things to notice is that the project site is actually built by processing the
[Github wiki pages](https://github.com/FamilySearch/gedcomx/wiki) that you saw at our last stop and publishing
them statically to an instance of [Google App Engine](https://appengine.google.com/). So any edits to wiki pages
won't get published automatically but will get pushed out with the next build.

Now let's take a look at some of the contents of the site.

The [[Developers Guide]] is intended to give developers the foundation for understanding how to use GEDCOM X from a
practical point of view. There's also some [[Code]] documentation that will get you closer to some actual running
code.

The GEDCOM X project specifies in a _conceptual model_ the important concepts and data types that are used to represent
genealogical data.  These core data concepts are defined independent of their representation, leaving options open for
representational variation.  As a need for a representational variant is identified, it should be specified and its
specification should become a part of the set of GEDCOM X specifications.  The GEDCOM X project defines two such
representations: one for [XML](http://en.wikipedia.org/wiki/Xml), and one for [JSON](http://en.wikipedia.org/wiki/JSON).
To start digging into the details the model, check out the [conceptual model specification](https://github.com/FamilySearch/gedcomx/blob/master/specifications/conceptual-model-specification.md).
To explore how these concepts are represented in XML, explore the [XML media type](https://github.com/FamilySearch/gedcomx/blob/master/specifications/xml-format-specification.md).
To explore how these concepts are represented in JSON, explore the [JSON media type](https://github.com/FamilySearch/gedcomx/blob/master/specifications/json-format-specification.md).

The official specifications of these media types provide the canonical definitions, but there is also some non-normative
documentation that is generated from the [Java implementation of the GEDCOM X specifications](https://github.com/FamilySearch/gedcomx-java).
You can see this documentation at the [media types index](http://www.gedcomx.org/media-types.html), where you can see how
GEDCOM X data is represented in XML and/or JSON. As you descend into this documentation, you'll find the documentation for
each data type. For example, the [person XML type](http://www.gedcomx.org/gx_Person_xml.html) provides some details about
how a `Person` is serialized to XML. There is similar documentation for the [person JSON type](http://www.gedcomx.org/gx_Person_json.html).

We'd like you to note any inconsistencies, rough edges, or missing pieces to each model and
[open an issue](https://github.com/FamilySearch/gedcomx/issues/new) so those things can be tracked and addressed.

### The File Format ###

GEDCOM X also [[defines a file format|https://github.com/FamilySearch/gedcomx/blob/master/specifications/file-format-specification.md]] that
will replace GEDCOM 5.5. Take the time to understand the file format and let us know about any problems you see with it by
[opening a new issue](https://github.com/FamilySearch/gedcomx/issues/new).

### Extensions ###

GEDCOM X is designed to be extensible. Take a look at the [[Extensions]] index to see if anything piques your interest.