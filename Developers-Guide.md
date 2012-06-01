### Quick Links

* [[Specs]]
* [[Data Models]]
* [Model Index](http://www.gedcomx.org/models.html)
* [[Code]]
* [[File Format]]
* [[Best Practices]]

Introduction
------------

This developers guide is designed to give an introduction to the patterns, conventions, and best practices
for developers producing and consuming the data defined by GEDCOM X. If you're looking for the developer documentation
for a specific model, refer to one of the following:

* [[Conclusion Model]]
* [[Source Metadata Model]]
* [[Contributor Metadata Model]]

The Specifications
------------------

Some of you may actually enjoy reading formal specifications. If this is you, [[start here|Specs]].

Serialization Formats
---------------------

GEDCOM X defines both an XML format and a JSON format for its elements and types, and there may be
definitions provided in the future for other serialization formats. While alternative formats
are defined for the convenience of application developers who for various reasons prefer them over XML, these formats
are to be considered non-normative within the scope of portability concerns.

Even though XML has undeniably lost a lot of favor within mainstream development communities, it is still the
ideal candidate for defining a stable, robust, platform-independent data model. All platforms have a rich
toolset for reading and writing XML, and XML has a mature, well-defined schema language that can be leveraged
to provide important modeling features such as namespacing and type inheritance.

To learn more about the definition of the standard JSON format see [[JSON Format]].

Types and Elements
------------------

A _data type_ is the definition for a particular piece of GEDCOM X data. The _data type_ defines the properties of
the data and their semantic meaning. For example, the `Person` data type specifies the properties of a GEDCOM X person by
stating that a GEDCOM X person can contain properties such as `name`, `gender`, `fact`, etc. A _data type_ is
identified by a URI.

An _element_ definition specifies how an _instance_ of a data type is defined. This is done by associating an
identifier with a data type so that consumers of GEDCOM X data can know how to parse the data type when they consume an
identified element. Element identifiers are [QNames](http://en.wikipedia.org/wiki/QName) and therefore consist of a name
and a namespace.

Element definitions may also supply a JSON wrapper name that is used to specify how a list of instances
of the data type is identified during parsing. In other words, when JSON parsers come across a property of that JSON
wrapper name, they can expect that the value of that property is a list of those elements.

todo: example illustrating data types, element names, and json wrapper names

GEDCOM X tries to adhere to the convention that names of _types_ are upper-case and names of _elements_ are lower-case.
There can be more than one _element_ of the same _type_. The GEDCOM X [model index](http://www.gedcomx.org/models.html)
defines contains all the types and elements, grouped by namespace.

Genealogical Resources
----------------------

The base type for the definition of genealogical data is the [genealogical resource](http://www.gedcomx.org/gx_GenealogicalResource.html).
Almost all GEDCOM X types are extensions of `GenealogicalResource`.

The `GenealogicalResource` type defines an [attribution](http://www.gedcomx.org/gx_Attribution.html) property
that is used to model the analysis that was done on a specific piece of information. Attribution includes a reference to the contributor
of the information and the proof statement that was supplied by the contributor. For more information, see "Attribution" below.

The `GenealogicalResource` type also specifies an `ID` attribute which defines a local identifier for that particular piece of data,
used as a handle to reference it from other data. (See "Resource References" below.) The `ID` attribute is
defined within the `http://www.w3.org/1999/02/22-rdf-syntax-ns#` namespace and is of type
[xml:ID](http://www.w3.org/TR/xmlschema-2/#ID).

It's important to note that the `ID` attribute is local to the context. This means that the `ID` is only reliably unique within a well-defined
context, such as a GEDCOM X file or a single Web service request.

Sets of Resources
-----------------

It's often necessary to supply a set of resources. A resource set is defined by RDF using the standard [RDF container
element](http://www.gedcomx.org/rdf_el_RDF.html). The RDF container element supports any number of elements of any type.

Persistent Identifiers
----------------------

Some resources support the notion of long-term persistence by specifying a _persistentId_ element. The _persistentId_ is
a URI that is designed to be globally unique across all systems. It is also a statement of long-term persistence
within the system that assigns the _persistentId_ to the resource. So if an application provides resources that have
persistent identifiers, the application is asserting that the URI defined by the _persistentId_ element will always provide
a response that either returns the resource, supplies its current location, or gives a valid reason that the resource
cannot be accessed (e.g. permission denied).

The idea behind persistent identifiers is to provide a reasonable amount of confidence to genealogical application designers
that the references to these resources won't break. For an example of an implementation of a persistent identifier, see
[Artifact Resource Key (ARK)](https://wiki.ucop.edu/display/Curation/ARK).

Resource References
-------------------

Data can reference other data. The most common case is when one top-level entity refers to another top-level entity.
For example, a conclusion person references the sources that support its conclusions. Another case is that a relationship
references the persons that are related.

Resource references conform to the conventions established by the
[Resource Description Framework (RDF)](http://www.w3.org/TR/2004/REC-rdf-primer-20040210/). A
[[URI|http://en.wikipedia.org/wiki/Uniform_Resource_Identifier]] is used to reference resources. The URI is provided using an 
attribute named `resource` on the reference element. For example, consider a conclusion person linking to its sources:

<pre class="prettyprint lang-xml">
&lt;person xmlns="http://gedcomx.org/conclusion/v1"
        xmlns:rdf="http://www.w3.org/1999/02/22-rdf-syntax-ns#">
  ...
  &lt;source rdf:resource="http://mydomain.com/sources/12345"/>
  &lt;source rdf:resource="http://mydomain.com/sources/67890"/>
  ...
&lt;/person>
</pre>

Some data may have multiple identifiers, and resource references may use any of those identifiers. Resource references may also
be local to the context. For example, consider the following set of resources that includes a relationship between two persons:

<pre class="prettyprint lang-xml">
&lt;rdf:RDF xmlns="http://gedcomx.org/conclusion/v1"
        xmlns:rdf="http://www.w3.org/1999/02/22-rdf-syntax-ns#">
  ...
  &lt;relationship>
    ...
    &lt;person1 rdf:resource="#12345"/>
    &lt;person2 rdf:resource="#67890"/>
    ...
  &lt;/relationship>
  &lt;person rdf:ID="12345">
    ...
  &lt;/person>
  &lt;persona rdf:ID="67890">
    ...
  &lt;/persona>
  ...
&lt;/rdf:RDF>
</pre>

For more information about URIs and resource references, a good reference is 
[Architecture of the World Wide Web, Volume One, Section 2.2](http://www.w3.org/TR/webarch/#id-resources). For more information
about RDF, start with the [RDF Primer](http://www.w3.org/TR/2004/REC-rdf-primer-20040210/). For further details about
GEDCOM X/RDF integration, see [[RDF Integration]].

Source References
-----------------

Referencing sources is so fundamental to genealogy that _source references_ merit special attention.
A _source reference_ is a _resource reference_ in which the referenced resource is being cited as
a source. Source references are critical to being able to evaluate the validity of genealogical data.

Sources can take the form of many different types of physical and digital resources. Books, census records,
images, sound recordings, collections, web pages, grave stones, and obituaries are all examples of potential
sources of genealogical information. As resource references, source references identify these resources using 
a URI.

In some cases, a source being cited doesn't have a URI that can be used to reference it. And in other cases,
the source being cited may have a URI, but the source doesn't supply enough metadata to accurately cite it. These cases
are common enough that source references may also supply a reference to a _description_ of the source in addition
to a reference to the source itself.

### Source Reference Examples ###

To see some common examples of source references, see [[Source Reference Examples]].

Source Descriptions
-------------------

Certain pieces of information are especially relevant in the proper citation of a source. These
include things like a [publication date](http://dublincore.org/documents/dcmi-terms/#terms-issued), an
[author](http://dublincore.org/documents/dcmi-terms/#terms-creator), a [publisher](http://dublincore.org/documents/dcmi-terms/#terms-publisher),
etc. We refer to these pieces of information as source _metadata_.

The [RDF Description](http://www.gedcomx.org/rdf_Description.html) element is used to provide source metadata.
A `Description` uses a [controlled vocabulary](http://en.wikipedia.org/wiki/Controlled_vocabulary) to describe something.
In this case, we're describing a source of some type. GEDCOM X recognizes the [Dublin Core Terms](http://dublincore.org/documents/dcmi-terms/)
as the controlled vocabulary to describe sources.

The [[Source Metadata Model]] provides additional detail about describing sources. See also the document
[Expressing Dublin Core metadata using the Resource Description Framework](http://dublincore.org/documents/2008/01/14/dc-rdf/)
and note the examples in [Appendix A](http://dublincore.org/documents/2008/01/14/dc-rdf/#app-a).

todo: supply some source description examples.

### Supplying Source Metadata ###

Some resources supply their source metadata as part of their definition. Of particular note are resources that are available on the World
Wide Web. [HTML](http://en.wikipedia.org/wiki/Html) web pages may supply source metadata using [RDFa](http://www.w3.org/TR/rdfa-in-html/).
(As a sidenote, RDFa may also be used to supply GEDCOM X data embedded into an HTML web page.) But even WWW resources that _don't_
have a standard means to supply source metadata as part of their representation (e.g. images) may supply it using
[HTTP headers](http://en.wikipedia.org/wiki/List_of_HTTP_headers). Alternatively, source metadata may also be supplied by requesting an alternate
representation (e.g. `application/rdf+xml`) of the same resource.

For details about how GEDCOM X integrates into the Resource Description Framework (including information about 
embedding conclusion and/or record data into HTML), see [[RDF Integration]].

For more information about requesting different representations of the same resource (i.e. "content negotiation") learn
about [REST](http://en.wikipedia.org/wiki/Representational_State_Transfer), and note the document 
[Best Practice Recipes for Publishing RDF Vocabularies](http://www.w3.org/TR/swbp-vocab-pub/#negotiation)

Controlled Vocabularies
-----------------------

GEDCOM X defines its own set of controlled vocabularies that are used to describe genealogical information. Examples
of these enumerated types include fact types (birth, death, christening, etc.), relationship types (couple, parent-child, etc.),
and name part types (given, surname, prefix, suffix, etc.).

Element of a controlled vocabulary are identified by URI, per [RDF](http://www.w3.org/TR/2004/REC-rdf-primer-20040210/). The
`http://gedcomx.org/` namespace is reserved for the well-known vocabularies that are defined by the GEDCOM X standard. Application
developers can extend the set of vocabularies by using URIs within a custom namespace. For more information about defining controlled
vocabularies, try starting with the [RDF Primer](http://www.w3.org/TR/2004/REC-rdf-primer-20040210/).

### User-Defined Types ###

Some applications allow users to supply their own text that describes a new ad-hoc vocabulary element. These types are known as
"user-defined types". Like known types or custom types, user-defined types are represented in the form of a URI. The URI scheme used
is `data:` and it is defined by [RFC 2397](http://tools.ietf.org/html/rfc2397). For example, to represent a user-defined fact
type of "Eagle Scout" the URI would be `data:,Eagle%20Scout`.

Attribution
-----------

In order to support the [proof standard](https://wiki.familysearch.org/en/Genealogical_Proof_Standard), all genealogical resources
support the notion of [attribution](http://www.gedcomx.org/gx_Attribution.html) is used to model the analysis that was done on a specific piece of information.
The attribution supplies a reference to the contributor of the data, the contributor's proof statement, and the contributor's level of
confidence about the data.

The attribution references the contributor via URI (standard resource reference). The standard definition of the contributor resource
is supplied by the [FOAF Vocabulary](http://xmlns.com/foaf/spec/). For more information about how to define a contributor, refer to
the [[Contributor Metadata Model]].

The attribution references the confidence level as elements of a controlled vocabulary. GEDCOM X defines a standard controlled vocabulary
as defined by Elizabeth Shown Mills in her book _Evidence Explained_, section 1.6, as follows:

* **Certainly**: The contributor has no reasonable doubt about the assertion, based upon sound research and good evidence.
* **Probably**: The contributor feels the assertion is more likely than not, based upon sound research and good evidence.
* **Possibly**: The contributor feels some evidence supports the assertion, but the assertion is far from proved.
* **Likely**: The contributor feels the odds weigh at least slightly in favor of the assertion.
* **Apparently**: The contributor has formed an impression or presumption, typically based upon common experience, but has not tested the matter.
* **Perhaps**: The contributor suggests that an idea is plausible, although it remains to be tested.

Note
----

Many genealogical applications support the notion of a note that a contributor can apply to a set of data. To support such
a notion, the [Note](http://www.gedcomx.org/gx_Note.html) is used. In the GEDCOM X model, notes are used strictly for applying
additional human-readable content and should not be used as a place to apply a proof statement (which belongs on an
`attribution`.

Collections
-----------

There is often a need to _describe_ a formal collection of something. Formal collections are defined using the
[collection element](http://www.gedcomx.org/gx_el_collection.html), which supplies metadata such as the title, publisher, bibliographic
citation, coverage, etc. of the collection as well as a list of items in the collection, referenced via URI.

todo: examples of collections?

Extensibility Support
---------------------

In order to provide extensibility and forwards-compatibility to the GEDCOM X model, custom elements and attributes
can be added to extensible data types. Caution should be exercised when leveraging extension points because custom elements 
added at the extension point are not guaranteed to be portable across systems or applications.

Consider the following example of an extension on a name conclusion of a person:

<pre class="prettyprint lang-xml">
&lt;person xmlns="http://gedcomx.org/conclusion/v1"
        xmlns:fs="http://familysearch.org/v1">
  ...
  &lt;name>
    ...
    &lt;fs:submitter>user:abcde&lt;/fs:submitter>
  &lt;/name>
  ...
&lt;/person>
</pre>