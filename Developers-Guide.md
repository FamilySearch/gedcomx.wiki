* [[Profiles]]
* [Namespaces](namespaces/index.html)
* [[Code]]
* [[File Format]]

Introduction
------------

This developers guide is designed to give an introduction to the patterns, conventions, and best practices
for developers producing and consuming the data defined by GEDCOM X. If you're looking for the developer documentation
for a specific namespace or profile, refer to one of the following:

* [[Record Developers Guide]]
* [[Source Developers Guide]]
* [[Metadata Developers Guide]]
* [[Conclusion Developers Guide]]

XML vs. JSON
------------

GEDCOM X defines both and XML format and a JSON format for its entities and data types. While the JSON format
is defined for the convenience of application developers who for various reasons prefer it over XML, it
is generally considered optional within the scope of portability concerns.

Even though XML has undeniably lost a lot of favor within mainstream development communities, it is still the
ideal candidate for defining a stable, robust, platform-independent data model. All platforms have a rich
toolset for reading and writing XML, and XML has a mature, well-defined schema language that can be leveraged
to provide important modeling features such as namespacing and type inheritance.

For this reason, the developer documentation uses XML constructs to describe the GEDCOM X model and to provide
examples of its use.

Types and Elements
------------------

A _data type_ is the definition for a particular piece of GEDCOM X data. For example, the `persona` data type
encapsulates the elements and attributes used to define a GEDCOM X persona. An _element_ definition specifies
the element name used for an _instance_ of a data type. While the name of the _element_ often matches the
name of its _type_, this is not always the case, and there can be more than one _element_ of the same type.
GEDCOM X namespaces group types and elements into a common namespace.

Local IDs
---------

Some data types specify an _id_ attribute which defines a local identifier for that particular piece of data,
used as a handle to reference it from other data. (See "Data References" below.) The _id_ attribute is
normally named "id" and is of type [xml:ID](http://www.w3.org/TR/xmlschema-2/#ID).

Unless specified otherwise, the _id_ is only reliably unique within a well-defined context specified by the application.
The _id_ doesn't have to be persistent (although many applications may implement it that way). For implications
of this, see "Data References" below.

Top-Level Resources
-------------------

Each GEDCOM X namespace normally provides a few definitions of top-level _resources_. Resource definitions are 
_elements_ that are intended to specify the top-level, standalone, uniquely identifiable entities for the 
namespace. Resources generally define the basic units of persistence for the namespace and as such have 
identifiers that are unique and consistent across the system or application that hosts them.

To support migration of resources from one system to another, many resource definitions support a list of 
[alternate ids](namespaces/gx_alternateId.html)that can be used to track their ids in other systems or applications.

Persistent Identifiers
----------------------

Some resources support the notion of long-term persistence by specifying a _persistentId_ element. The _persistentId_ is
a URI that is designed to be globally unique across all systems. It is also a statement of long-term persistence
within the system that assigns the _persistentId_ to the resource. So if an application provides resources that have
persistent identifiers, the application is asserting that the URI defined by the _persistentId_ element will always provide
a response that either returns the resource, supplies its current location, or gives a valid reason that the resource
cannot be accessed (e.g. permission denied).

The idea behind persistent identifiers is to provide a reasonable amount of confidence to genealogical application designers
that the references to these resources won't break.

todo: Refer to the PAL specification.

Resource References
-------------------

Data can reference (or link to) other data. The most common case is when one resource refers to another resource. For example,
a conclusion person references the sources that support its conclusions. However, there are other notable references
to data that are not top-level resources. For example, a relationship in a record resource refers to its personas that are 
defined within the same record.

A [[URI|http://en.wikipedia.org/wiki/Uniform_Resource_Identifier]] is used to reference data.

The standard way to reference data is with an attribute named _href_ on the link element. In XML format, the _href_
attribute is defined in the `http://www.w3.org/1999/xlink` namespace. For example, a conclusion person linking to its 
sources:

```xml
<person xmlns="http://gedcomx.org/conclusion/v1" xmlns:xlink="http://www.w3.org/1999/xlink">
  ...
  <source xlink:href="http://gedcomx.org/source/12345"/>
  <source xlink:href="http://gedcomx.org/source/67890"/>
  ...
</person>
```

References to resources that have been assigned a _persistentId_ should use the _persistentId_ as the value of the _href_ attribute.
References to data that do not have a _persistentId_ should be done using a URI fragment. For example, a record relationship
referencing its personas, all within the context of a record:

```xml
<record xmlns="http://gedcomx.org/record/v1" xmlns:xlink="http://www.w3.org/1999/xlink">
  ...
  <persona id="12345">
    ...
  </persona>
  <persona id="67890">
    ...
  </persona>
  <relationship>
    <persona1 xlink:href="#12345"/>
    <persona2 xlink:href="#67890"/>
  </relationship>
  ...
</person>
```

For more information about URIs and resource references, a good reference is 
[Architecture of the World Wide Web, Volume One, Section 2.2](http://www.w3.org/TR/webarch/#id-resources)

Enumerated QName Types
----------------------

There are a handful of different enumerations of types of genealogical data that are shared across the GEDCOM X domain. Exmaples
of these enumerated types include event types (birth, death, christening, etc.), relationship types (couple, parent-child, etc.),
and name part types (given, surname, prefix, suffix, etc.).

In order for the model to retain flexibility as more types are added and to provide a mechanism whereby custom types can be added,
the lists of enumerated types are not fixed. Instead, enumerated types are specified as [QNames](http://en.wikipedia.org/wiki/Qname).
The `http://gedcomx.org/types` namespace is reserved for the well-known set of enumerated QName types that are defined by the GEDCOM X
standard. Application developers can extend the set of well-known types by using QNames within a custom namespace.

Extension Points
----------------

In order to provide extensibility to the GEDCOM X model, certain data types support the notion of an "extension point".
An "extension point" is an element on a data type to which any custom element can be added. The element is usually named
"ext". Caution should be exercised when leveraging extension points because custom elements added at the extension point
are not guaranteed to be portable across systems or applications.

Consider the following example of an extension point on a name conclusion of a conclusion person:

```xml
<person xmlns="http://gedcomx.org/conclusion/v1" xmlns:fs="http://familysearch.org/v1">
  ...
  <name>
    ...
    <ext>
      <fs:submitter>user:abcde</fs:submitter>
    </ext>
  </name>
  ...
</person>
```
