### Quick Links

* [[Specs]]
* [[Data Model]]
* [[Code]]
* [[File Format]]
* [[Best Practices]]

Introduction
------------

This developers guide is designed to give an introduction to the patterns, conventions, and best practices
for developers producing and consuming the data defined by GEDCOM X. If you're looking for more detail
to the specifics of a data type or element, refer to the [[Data Model]].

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
There can be more than one _element_ of the same _type_. The GEDCOM X [model index](http://www.gedcomx.org/gx.html)
references all the types and elements.

Resource References
-------------------

Data can reference other data. The most common case is when one top-level entity refers to another top-level entity.
For example, a person references the sources that support its conclusions. Another case is when a relationship
references the persons that are related.

A [[URI|http://en.wikipedia.org/wiki/Uniform_Resource_Identifier]] is used to reference resources. The URI is provided using an
attribute named `resource` on the reference element. For example, consider a relationship between two persons:

<pre class="prettyprint lang-xml">
&lt;relationship xmlns="http://gedcomx.org/v1">
  ...
  &lt;person1 resource="http://mydomain.com/persons/12345"/>
  &lt;person2 resource="http://mydomain.com/persons/67890"/>
  ...
&lt;/relationship>
</pre>

For more information about URIs and resource references, a good reference is
[Architecture of the World Wide Web, Volume One, Section 2.2](http://www.w3.org/TR/webarch/#id-resources).

Controlled Vocabularies
-----------------------

GEDCOM X defines its own set of controlled vocabularies that are used to describe genealogical information. Examples
of these enumerated types include fact types (birth, death, christening, etc.), relationship types (couple, parent-child, etc.),
and name part types (given, surname, prefix, suffix, etc.).

Element of a controlled vocabulary are identified by URI. The `http://gedcomx.org/` namespace is reserved for the well-known vocabularies
that are defined by GEDCOM X. Application developers can extend the set of vocabularies by using URIs within a custom namespace.

### User-Defined Types ###

Some applications allow users to supply their own text that describes a new ad-hoc vocabulary element. These types are known as
"user-defined types". Like known types or custom types, user-defined types are represented in the form of a URI. The URI scheme used
is `data:` and it is defined by [RFC 2397](http://tools.ietf.org/html/rfc2397). For example, to represent a user-defined fact
type of "Eagle Scout" the URI would be `data:,Eagle%20Scout`.

Extensibility Support
---------------------

In order to provide extensibility and forwards-compatibility to the GEDCOM X model, custom elements and attributes
can be added to extensible data types. Caution should be exercised when leveraging extension points because custom elements 
added at the extension point are not guaranteed to be portable across systems or applications.

Consider the following example of an extension on a name conclusion of a person:

<pre class="prettyprint lang-xml">
&lt;person xmlns="http://gedcomx.org/v1"
        xmlns:fs="http://familysearch.org/v1">
  ...
  &lt;name>
    ...
    &lt;fs:submitter>user:abcde&lt;/fs:submitter>
  &lt;/name>
  ...
&lt;/person>
</pre>