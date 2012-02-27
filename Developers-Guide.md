* [[Data Models]]
* [Models](http://www.gedcomx.org/model/index.html)
* [[Code]]
* [[File Format]]

Introduction
------------

This developers guide is designed to give an introduction to the patterns, conventions, and best practices
for developers producing and consuming the data defined by GEDCOM X. If you're looking for the developer documentation
for a specific model, refer to one of the following:

* [[Record Model]]
* [[Conclusion Model]]
* [[Metadata Model]]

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

For this reason, the developer documentation uses XML constructs to describe the GEDCOM X model and to provide
examples of its use.

To learn more about the definition of the standard JSON format see [[JSON Format]].

Types and Elements
------------------

A _data type_ is the definition for a particular piece of GEDCOM X data. For example, the `persona` data type
encapsulates the elements and attributes used to define a GEDCOM X persona. An _element_ definition specifies
the element name used for an _instance_ of a data type. GEDCOM X tries to adhere to the convention that
names of _types_ are upper-case and names of _elements_ are lower-case.  There can be more than one _element_ of
the same _type_. GEDCOM X [models](http://www.gedcomx.org/model/index.html) are used to group types and elements into a common namespace.

Genealogical Resources
----------------------

The base type for the definition of genealogical data is the [genealogical resource](http://www.gedcomx.org/model/gx_GenealogicalResource.html).
The `GenealogicalResource` type defines support for [attribution](http://www.gedcomx.org/model/gx_Attribution.html) metadata
that supplies the means to support the [proof standard](https://wiki.familysearch.org/en/Genealogical_Proof_Standard) by
referencing the contributor of the data and an explanation (i.e. the proof statement).

The `GenealogicalResource` type also specifies an `ID` attribute which defines a local identifier for that particular piece of data,
used as a handle to reference it from other data. (See "Data References" below.) The `ID` attribute is
defined within the `http://www.w3.org/1999/02/22-rdf-syntax-ns#` namespace and is of type 
[xml:ID](http://www.w3.org/TR/xmlschema-2/#ID).

Unless specified otherwise, the `ID` is only reliably unique within a well-defined context specified by the application.
The `ID` doesn't have to be persistent (although many applications may implement it that way). For implications
of this, see "Data References" below.

Genealogical Entities
---------------------

Each GEDCOM X namespace normally provides a few definitions of "top-level resources". These top-level resources are
specialized types of genealogical resources that are intended to specify the first-class, top-level, standalone, uniquely
identifiable _elements_ for the namespace. These entities generally define the basic units of persistence for the
namespace and as such have identifiers that are unique and consistent across the system or application that hosts them.

The base type for the definition of an entity is the [genealogical entity](http://www.gedcomx.org/model/gx_GenealogicalEntity.html). The
`GenealogicalEntity` type defines supports for persistent identifiers, sources, source metadata, and notes. To support
migration of resources from one system to another, genealogical entities also support a list of
[alternate ids](http://www.gedcomx.org/model/gx_AlternateId.html) that can be used to track their ids in other systems or applications.

For more information about the properties common to a [genealogical entity](http://www.gedcomx.org/model/gx_GenealogicalEntity.html), see
the section below.

Sets of Resources
-----------------

It's often necessary to supply a set of resources. A resource set is defined by RDF using the standard [RDF container
element](http://www.gedcomx.org/model/rdf_el_RDF.html). The RDF container element supports any number of elements of any type.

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

Data can reference (or link to) other data. The most common case is when one resource refers to another resource. For example,
a conclusion person references the sources that support its conclusions. However, there are other notable references
to data that are not top-level resources. For example, a relationship in a record resource refers to its personas that are 
defined within the same record.

Resource references conform to the conventions established by the 
[Resource Description Framework (RDF)](http://www.w3.org/TR/2004/REC-rdf-primer-20040210/). A 
[[URI|http://en.wikipedia.org/wiki/Uniform_Resource_Identifier]] is used to reference resources. The URI is provided using an 
attribute named `resource` on the reference element. In XML format, the `resource` attribute is defined in the 
`http://www.w3.org/1999/02/22-rdf-syntax-ns#` namespace. For example, a conclusion person linking to its sources:

<pre class="prettyprint lang-xml">
&lt;person xmlns="http://gedcomx.org/conclusion/v1"
        xmlns:gx="http://gedcomx.org/"
        xmlns:rdf="http://www.w3.org/1999/02/22-rdf-syntax-ns#">
  ...
  &lt;gx:source rdf:resource="http://gedcomx.org/source/12345"/>
  &lt;gx:source rdf:resource="http://gedcomx.org/source/67890"/>
  ...
&lt;/person>
</pre>

References to resources that have been assigned a _persistentId_ should use the _persistentId_ as the value of the _resource_ attribute.
References to data that do not have a _persistentId_ should be done using a URI fragment. For example, a record relationship
referencing its personas within the context of a record:

<pre class="prettyprint lang-xml">
&lt;record xmlns="http://gedcomx.org/record/v1"
        xmlns:rdf="http://www.w3.org/1999/02/22-rdf-syntax-ns#">
  ...
  &lt;persona rdf:ID="12345">
    ...
  &lt;/persona>
  &lt;persona rdf:ID="67890">
    ...
  &lt;/persona>
  &lt;relationship>
    &lt;persona1 rdf:resource="#12345"/>
    &lt;persona2 rdr:resource="#67890"/>
  &lt;/relationship>
  ...
&lt;/record>
</pre>

For more information about URIs and resource references, a good reference is 
[Architecture of the World Wide Web, Volume One, Section 2.2](http://www.w3.org/TR/webarch/#id-resources). For more information
about RDF, start with the [RDF Primer](http://www.w3.org/TR/2004/REC-rdf-primer-20040210/). For futher details about
GEDCOM X/RDF integration, see [[RDF Integration]].

Source References
-----------------

Referencing sources is so fundamental to genealogy that _source references_ merit special attention.
A _source reference_ is a _resource reference_ in which the referenced resource is being cited as
a source. Source references are critical to being able to evaluate the validity of genealogical data.
The models for both [[conclusion|Conclusion Model]] data and [[record|Record Model]] data use
source references.

Sources can take the form of many different types of physical and digital resources. Books, census records,
images, sound recordings, collections, web pages, grave stones, and obituaries are all examples of potential
sources of genealogical information. As resource references, source references identify these resources using 
a URI. Source references may also supply information about the type of resource being cited as a source
using the `gx:type` attribute (`gx` being the namespace prefix for the `http://gedcomx.org/` namespace).
GEDCOM X recognizes the [Dublin Core Type Vocabulary](http://dublincore.org/documents/dcmi-type-vocabulary/) to
define valid source types and enhances it by adding the following types:

Type | Description
-----|------------
`http://gedcomx.org/record/v1/Record` | A [record](http://www.gedcomx.org/model/gxr_el_record.html).
`http://gedcomx.org/record/v1/Persona` | A [persona](http://www.gedcomx.org/model/gxr_Persona.html) in a record.
`http://gedcomx.org/conclusion/v1/Person` | A [conclusion person](http://www.gedcomx.org/model/gxc_el_person.html).

### Source Reference Examples ###

To see some common examples of source references, see [[Source Reference Examples]].

### Source Metadata ###

Certain pieces of information are especially relevant in the proper citation of a source. These
include things like a [publication date](http://dublincore.org/documents/dcmi-terms/#terms-issued), an
[author](http://dublincore.org/documents/dcmi-terms/#terms-creator), a [publisher](http://dublincore.org/documents/dcmi-terms/#terms-publisher),
and (perhaps the most relevant) the [bibliographic citation](http://dublincore.org/documents/dcmi-terms/#terms-bibliographicCitation).
We refer to these pieces of information as source _metadata_.

Some resources referenced by _source references_ may not resolve to the actual resource being cited but instead
may resolve to a _description_ of the resource. This is especially relevant when referencing sources that do
not have a resolvable URI such as physical books or gravestones. GEDCOM X recognizes the `RDF Description` with
[Dublin Core Terms](http://dublincore.org/documents/dcmi-terms/) to provide a description of the resource.

The [[Metadata Model]] provides additional detail about describing resources. See also the document
[Expressing Dublin Core metadata using the Resource Description Framework](http://dublincore.org/documents/2008/01/14/dc-rdf/)
and note the examples in [Appendix A](http://dublincore.org/documents/2008/01/14/dc-rdf/#app-a).

### Supplying Source Metadata ###

Some resources supply their source metadata as part of their definition. This is true of all the GEDCOM X data
types such as [Record](http://www.gedcomx.org/model/gxr_Record.html), [Persona](http://www.gedcomx.org/model/gxr_Persona.html), and
[Person](http://www.gedcomx.org/model/gxc_Person.html). This means that all GEDCOM X entities (including conclusion entities) can
be cited as evidence to support other conclusions. Other types of resources may also supply source metadata,
depending on whether the resource provider supplies this metadata.

Of particular note are resources that are available on the World Wide Web. [HTML](http://en.wikipedia.org/wiki/Html) web
pages may supply source metadata using [RDFa](http://www.w3.org/TR/rdfa-in-html/). (As a sidenote, RDFa may
also be used to supply [[conclusion|Conclusion Model]] data and [[record|Record Model]] data embedded into
an HTML web page.) But even WWW resources that _don't_ have a standard means to supply source metadata as
part of their representation (e.g. images) may supply it using [HTTP headers](http://en.wikipedia.org/wiki/List_of_HTTP_headers),
or source metadata may also be supplied by requesting an alternate representation (e.g. `application/rdf+xml`) of the same resource.

For details about how GEDCOM X integrates into the Resource Description Framework (including information about 
embedding conclusion and/or record data into HTML), see [[RDF Integration]].

For more information about requesting different representations of the same resource (i.e. "content negotiation") learn
about [REST](http://en.wikipedia.org/wiki/Representational_State_Transfer), and note the document 
[Best Practice Recipes for Publishing RDF Vocabularies](http://www.w3.org/TR/swbp-vocab-pub/#negotiation)

Enumerated Types
----------------

There are a handful of different enumerations of types of genealogical data that are shared across the GEDCOM X domain. Exmaples
of these enumerated types include fact types (birth, death, christening, etc.), relationship types (couple, parent-child, etc.),
and name part types (given, surname, prefix, suffix, etc.).

Types are identified by URI. The `http://gedcomx.org/` namespace is reserved for the well-known sets of types that are defined
by the GEDCOM X standard. Application developers can extend the set of well-known types by using URIs within a custom namespace.

### User-Defined Types ###

Some applications allow users to supply their own text that describes a type. These types are known as "user-defined types".
Like known types or custom types, user-defined types are represented in the form of a URI. The URI scheme used is `data:`
and it is defined by [RFC 2397](http://tools.ietf.org/html/rfc2397). For example, to represent a user-defined characteristic
type of "Eagle Scout" the URI would be `data:,Eagle%20Scout`.

Attribution
-----------

In order to support the [proof standard](https://wiki.familysearch.org/en/Genealogical_Proof_Standard), all genealogical resources
support the notion of [attribution](http://www.gedcomx.org/model/gx_Attribution.html) that supplies a reference to the contributor of the data, a place
to put a proof statement, and the contributor's level of confidence about the data.

The attribution references the contributor via URI (standard resource reference). The standard definition of the contributor resource
is supplied by the [FOAF Vocabulary](http://xmlns.com/foaf/spec/). For more information about how to define a contributor, refer to
the [[Metadata Model]].

The attribution references the confidence level via URI. GEDCOM X defined a standard set of known confidence levels that are
defined by Elizabeth Shown Mills in her book _Evidence Explained_, section 1.6, as follows:

* **Certainly**: The contributor has no reasonable doubt about the assertion, based upon sound research and good evidence.
* **Probably**: The contributor feels the assertion is more likely than not, based upon sound research and good evidence.
* **Possibly**: The contributor feels some evidence supports the assertion, but the assertion is far from proved.
* **Likely**: The contributor feels the odds weigh at least slightly in favor of the assertion.
* **Apparently**: The contributor has formed an impression or presumption, typically based upon common experience, but has not tested the matter.
* **Perhaps**: The contributor suggests that an idea is plausible, although it remains to be tested.

Note
----

Many genealogical applications support the notion of a note that a contributor can apply to a set of data. To support such
a notion, the [Note](http://www.gedcomx.org/model/gx_Note.html) is used and applied to any instance of
[Genealogical Resource](http://www.gedcomx.org/model/gx_GenealogicalResource.html). In the GEDCOM X model, notes are used strictly for applying
additional human-readable content and should not be used as a place to apply a proof statement (which belongs on an
`attribution`.

Collections
-----------

There is often a need to _describe_ a formal collection of something. A common example of this is a record collection, such as the 1940
U.S. census. Formal collections are defined using the [collection element](http://www.gedcomx.org/model/gx_el_collection.html), which supplies metadata
such as the title, publisher, bibliographic citation, coverage, etc. of the collection as well as a list of items in the collection,
referenced via URI.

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