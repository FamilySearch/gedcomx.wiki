Introduction
------------

Welcome to the self-guided tour of the GEDCOM X project. This tour is designed to get you acquainted with
how things flow on this project. The hope is that at the end of this tour, you'll feel comfortable participating
in the project.

Github
------

The first stop on our project tour is [Github](https://github.com). Github provides a rich set of collaboration
tools and an open platform that is second to none.

The official home for the GEDCOM X project is at [FamilySearch/gedcomx](https://github.com/FamilySearch/gedcomx).
Note that the first thing you'll see when you visit the project is the source repository. The source repository
is the canonical place for the specification documents that define GEDCOM X, which are located in the
[/specifications](https://github.com/FamilySearch/gedcomx/tree/master/specifications) directory. For more information
about the specifications, see [[Specifications]].

Since you're here at the main project, go ahead and click on the "Watch" button at the top-right of the page.
When you "watch" a project, you'll start getting notifications about the project's activity. You can configure
how noisy those notifications are at the [notification center](https://github.com/account/notifications).

The [issue tracker](https://github.com/FamilySearch/gedcomx/issues) is where all of the issues are logged.

The [wiki](https://github.com/FamilySearch/gedcomx/wiki) is the place where the documentation pages are maintained.
You can see _this_ page, for example, [right here](https://github.com/FamilySearch/gedcomx/wiki/Self-Guided-Tour).
A wiki page can actually be authored in a variety of different wiki formats (see [GitHub markup](https://github.com/github/markup))
but the majority of pages are authored in [Markdown](http://daringfireball.net/projects/markdown/).

We'd like to invite you to sign our [guest book](https://github.com/FamilySearch/gedcomx/wiki/Guest-Book). If you need
to, take some time to learn a bit of [Markdown](http://daringfireball.net/projects/markdown/), then edit the wiki page
and add your name to the end of the table.

While you're there at the guest book, why don't you choose one of the others and follow them on Github? You can do that by
visiting their Github profile page and clicking on the "Follow" button. Don't worry, you won't start getting spammed
with activity streams or anything (unless you want to).

Github also provides the means to publish the blog using [Github Pages](http://pages.github.com/). [Check it out](http://familysearch.github.com/gedcomx/).
[Here's the feed](http://familysearch.github.com/gedcomx/atom.xml).

Users and Developers Forum
--------------------------

We've set up the [GEDCOM X Users and Developers Forum](https://groups.google.com/forum/?fromgroups#!forum/gedcomx) that
you can use to connect with others who are participating in the GEDCOM X project. We'd love to have you join!

Project Site
------------

The GEDCOM X project site is at [gedcomx.org](http://www.gedcomx.org).

One of the first things to notice is that the project site is actually built by processing the
[Github wiki pages](https://github.com/FamilySearch/gedcomx/wiki) and publishing them statically to an instance
of [Google App Engine](https://appengine.google.com/). So any edits to wiki pages won't get published automatically
but will get pushed out with the next build.

Now let's take a look at some of the contents of the site.

The [[Developers Guide]] is intended to give developers the foundation for understanding how to use GEDCOM X from a
practical point of view. There's also some [[Code]] documentation that will get you closer to some actual running
code.

The GEDCOM X project specifies in a _conceptual model_ the important concepts and data types that are used to represent
genealogical data.  These core data concepts are defined independent of their representation, establishing a basis for
having different representations of the same data.  The GEDCOM X project defines two such representations: one for
[XML](http://en.wikipedia.org/wiki/Xml), and one for [JSON](http://en.wikipedia.org/wiki/JSON). To start digging into the
details of the model, check out the [conceptual model specification](https://github.com/FamilySearch/gedcomx/blob/master/specifications/conceptual-model-specification.md).
To explore how these concepts are represented in XML, explore the [XML media type](https://github.com/FamilySearch/gedcomx/blob/master/specifications/xml-format-specification.md).
To explore how these concepts are represented in JSON, explore the [JSON media type](https://github.com/FamilySearch/gedcomx/blob/master/specifications/json-format-specification.md).

The official specifications of these media types provide the canonical definitions, but there is also some non-normative
documentation that is generated from the [Java implementation of the GEDCOM X specifications](https://github.com/FamilySearch/gedcomx-java).
You can see this documentation at the [data formats index](http://www.gedcomx.org/data-formats.html), where you can see how
GEDCOM X data is represented in XML and/or JSON. As you descend into this documentation, you'll find the documentation for
each data type. For example, the [person XML type](http://www.gedcomx.org/gx_Person_xml.html) provides some details about
how a `Person` is serialized to XML. There is similar documentation for the [person JSON type](http://www.gedcomx.org/gx_Person_json.html).

We'd like you to note any inconsistencies, rough edges, or missing pieces to each model and
report it, either via the [forum](https://groups.google.com/forum/?fromgroups#!forum/gedcomx) or by
[opening an issue](https://github.com/FamilySearch/gedcomx/issues/new) so those things can be tracked and addressed.

### The File Format ###

GEDCOM X also [[defines a file format|https://github.com/FamilySearch/gedcomx/blob/master/specifications/file-format-specification.md]] that
will replace GEDCOM 5.5. Take the time to understand the file format and let us know about any problems you see with it by
[opening a new issue](https://github.com/FamilySearch/gedcomx/issues/new).

### Extensions ###

GEDCOM X is designed to be extensible. Take a look at the [[Extensions]] index to see if anything piques your interest.