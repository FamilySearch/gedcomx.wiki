* [[Profiles]]
* [Namespaces](namespaces/index.html)
* [[Code]]
* [[File Format]]

Introduction
------------

This developers guide is designed to give an introduction to the patterns, conventions, and best practices
for developers producing and consuming the data defined by GEDCOM X. If you're looking for the developer documentation
for a specific namespace or profile, those guides are found in a separate space, associated with the profile
you're interested in. See [[Profiles]] or [Namespaces](namespaces/index.html) for more specifics. If you want
to get your hands on some actual code, refer to the [[code documentation|Code]].

XML vs. JSON
------------

GEDCOM X defines both and XML format and a JSON format for its entities and data types. While the JSON format
is defined for the convenience of application developers who (for various reasons) prefer it over XML, it
is generally considered optional within the scope of portability concerns.

Even though XML has undeniably lost a lot of favor within mainstream development communities, it is still the
ideal candidate for defining a stable, robust, platform-independent data model. All platforms have a rich
toolset for reading and writing XML, and XML has a mature, well-defined schema language that can be leveraged
to provide important modeling features such as namespacing and type inheritance.

For this reason, the developer documentation uses XML constructs to desribe the GEDCOM X model and to provide
examples of its use.

Data Types
----------

A data type is the definition for a particular piece of GEDCOM X data. For example, the _persona_ data type
encapsulates the elements and attributes used to define a GEDCOM X persona. GEDCOM X namespaces group sets
of data types into a common namespace.

Local IDs
---------

Some data types specify an _id_ attribute which defines a local identifier for that particular piece of data,
used as a handle to reference it from other data. (See "Data References" below.) The _id_ attribute is
normally named "id" and is of type [xml:ID](http://www.w3.org/TR/xmlschema-2/#ID).

Unless specified otherwise, the _id_ is only reliably unique within a well-defined context specified by the application.
The _id_ doesn't have to be persistent (although many applications may implement it that way). For implications
of this, see "Data References" below.

Entities
--------

Each GEDCOM X namespace normally defines a few _entities_. Entities are data types that are generally intended to
be the top-level, standalone data definitions for the namespace. Entities are generally the basic units of persistence
for the namespace and as such have identifiers that are unique and consistent across the system or application
that hosts them.

To support migration of entities from one system to another, many entities support a list of [alternate ids](namespaces/gx_alternateId.html)
that can be used to track their ids in other systems or applications.

Persistent Identifiers
----------------------

Some entities support the notion of long-term persistence by specifying a _persistentId_ element. The _persistentId_ is
a URI that is designed to be globally unique across all systems. It is also a statement of long-term persistence
within the system that assigns the _persistentId_ to the entity. So if an application provides entities that have
persistent identifiers, the application is asserting that the URI defined by the _persistentId_ element will always provide
with a response that either returns the entity, supplies its current location, or gives a valid reason that the entity
cannot be accessed (e.g. permission denied).

The idea behind persistent identifiers is to provide a reasonable amount of confidence to genealogical application designers
that the links to these entities won't break.

todo: Refer to the PAL specification.

Data References
---------------

Data can reference (or link to) other data. The most common case is when one entity refers to another entity. For example,
a conclusion person references the source entities that support its conclusions. However, there are other notable references
to data that are not entities. For example, a relationship in a record entity refers to its personas that are defined within
the same record.

In both cases, a [[URI|http://en.wikipedia.org/wiki/Uniform_Resource_Identifier]] is used to reference data.

The standard way to reference data is with an attribute named _href_ on the link element. In XML format, the _href_
attribute is defined in the `http://www.w3.org/1999/xlink` namespace. For example, a conclusion person linking to its source
entities:

```xml
<person xmlns="http://gedcomx.org/conclusion/v1" xmlns:xlink="http://www.w3.org/1999/xlink">
  ...
  <source xlink:href="http://gedcomx.org/source/12345"/>
  <source xlink:href="http://gedcomx.org/source/67890"/>
  ...
</person>
```

Links to entities that have been assigned a _persistentId_ should use the _persistentId_ as the value of the _href_ attribute.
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

Enumerated QName Types
----------------------

There are a handful if different enumerations of types of genealogical data that are shared across the GEDCOM X domain. Exmaples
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