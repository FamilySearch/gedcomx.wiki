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

The GEDCOM X project defines both a standard _model_ for genealogical data, which can be expressed in multiple formats,
the most common being [XML](http://en.wikipedia.org/wiki/Xml) or [JSON](http://en.wikipedia.org/wiki/JSON). To start
digging into the details the model, check out the [[Data Models]] page. One of the first things you'll note is that
there are actually multiple models that are each designed for a distinct purpose.

The UML diagrams are maintained "by hand" and thereby differ from the more detailed documentation that is generated
from the canonical definitions of the types and properties, maintained in the [source repository](https://github.com/FamilySearch/gedcomx)
that you visited at the last stop. This detailed generated documentation is published under the [models](http://www.gedcomx.org/models.html)
path of the site. The detailed generated documentation provides documentation for each type and its properties. You'll
also find some example XML and JSON to help you see what the data looks like in its serialized form.

Let's take a look at the [documentation for the person type](http://www.gedcomx.org/gxc_Person.html), which is part of the `conclusion` model. Note
the properties of `person` and what an instance of the `person` type looks like in XML and JSON. Do the same for
[relationship](http://www.gedcomx.org/gxc_Relationship.html).

We'd like you to note any inconsistencies, rough edges, or missing pieces to each model and
[open an issue](https://github.com/FamilySearch/gedcomx/issues/new) so those things can be tracked and addressed.

### The File Format ###

GEDCOM X also [[defines a file format|File Format]] that will replace GEDCOM 5.5. Take the time to understand the file format and
let us know about any problems you see with it by [opening a new issue](https://github.com/FamilySearch/gedcomx/issues/new).

### Extensions ###

GEDCOM X is designed to be extensible. Take a look at the [[Extensions]] index to see if anything piques your interest.

### Migration Paths ###

Check out the [[Migration Paths]] document which will point you to the documentation that is available for migrating to the new
genealogical data standard. Take particular note of the [[Legacy GEDCOM Migration Path]] which details how GEDCOM 5.5
structures are handled in the new model.

[[Next Stop: Building The Project|Self Guided Tour Building The Project]]