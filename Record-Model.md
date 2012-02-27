* [[General Developers Guide|Developers Guide]]
* [Record Model Elements and Types](http://www.gedcomx.org/model/gxr.html)
* [[Code]]

Introduction
------------

The GEDCOM X record model provides the data structures that are used for defining the _content_ of an artifact.
For example, a census that lists a John Smith born January 1, 1880 can be _extracted_ to result in structured data
called a _record_ that specifies a _persona_ with a name "John Smith" and a birth event with "January 1, 1880" as the
text of the date.

#### Open Issues ####

The open issues for the record model are managed on the [GitHub issue tracker](https://github.com/FamilySearch/gedcomx/issues?labels=record&state=open)

Data Model
----------

The following is a [[UML|http://en.wikipedia.org/wiki/Unified_Modeling_Language]] diagram of the record model.
To see it closer, click on the image.

<a href="record-uml.png"><img src="record-uml.png" width="740" alt="Record UML"/></a>

The Record
----------

The basic building block of the contents of an artifact is a _record_. The definition of the boundaries of a record is intentionally
left loose to allow enough flexibility to extract a wide variety of artifacts. For example, a birth certificate might be extracted
to a single record while a census would be extracted to thousands of records.

A record consists of _fields_ that are grouped into logical structures. These include _facts_ in which _personas_ play a _role_ and
are connected to other personas via _relationships_. For details about the structure of record and to see an example of the
record in XML and JSON, see the [Record Data Type](http://www.gedcomx.org/model/gxr_Record.html).

### Fields ###

A field is the basic unit that makes up a record. Fields are sections of the artifact from which the record is defined. For example,
the layout of a census is often tabular, made up of rows and columns. Each cell in the table could a field. Examples of fields in the
record model include the name of a persona or the date of an event. The level of granularity of a field varies from record to record.
For example, some records define the entire date of an event as a single field while others break down the date into finer-grained
fields (e.g. day, month, year).

For details about a field and its properties, see the [Field Data Type](http://www.gedcomx.org/model/gxr_Field.html).

### Personas ###

A _persona_ is the bag of data about a single person as found in a single record.

Personas may have a _persistentId_. This provides a mechanism whereby conclusions can be based on (and link to) a persona in a record.
For more information about persistent identifiers, see the [[general developers guide|Developers Guide]].

### Linking to Sources ###

Records refer to the media from which they were extracted. This is done using [resource references](http://www.gedcomx.org/model/rdf_ResourceReference.html).
For more information on resource references, see the [[general developers guide|Developers Guide]].

Record Collections
------------------

Records can be grouped into collections. For more information about record collections, see the
[Record Collection Data Type](http://www.gedcomx.org/model/gxr_RecordCollection.html).
