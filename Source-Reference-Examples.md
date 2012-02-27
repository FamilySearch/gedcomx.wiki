* [[Developers Guide]]

Introduction
------------

This document intends to provide examples for citing sources in common scenarios using the GEDCOM X model.
For more information about source references, see the appropriate section in the [[Developers Guide]].

Citing Online Extracted Record Data
---------------------------------

### Scenario

A user cites an online, extracted census record to support the name of an ancestor in her pedigree.

### Model Description

Since the census record is extracted, a [GEDCOM X record entity](http://www.gedcomx.org/model/gxr_el_record.html) is available
to be cited. Since the record entity is online, it has a URI that is used to identify it (hopefully a persistent
identifier). The conclusion person contains a [name conclusion](http://www.gedcomx.org/model/gxc_Name.html) that contains a list
of source references. One of those source references identifies the record being cited by its URI.

### Example

**online record**

<pre class="prettyprint lang-xml">
&lt;record xmlns="http://gedcomx.org/record/v1/"
    xmlns:gx="http://gedcomx.org/"
    xmlns:rdf="http://www.w3.org/1999/02/22-rdf-syntax-ns#">
  &lt;rdf:type rdf:resource="http://gedcomx.org/Census"/>
  &lt;gx:persistentId>http://familysearch.org/ark:/12345&lt;/gx:persistentId>
  ...
&lt;/record>
</pre>

**conclusion person**

<pre class="prettyprint lang-xml">
&lt;person xmlns="http://gedcomx.org/conclusion/v1/"
      xmlns:gx="http://gedcomx.org/"
      xmlns:rdf="http://www.w3.org/1999/02/22-rdf-syntax-ns#">
  ...
  &lt;name>
    ...
    &lt;gx:source rdf:resource="http://familysearch.org/ark:/12345">
      &lt;rdf:type rdf:resource="http://gedcomx.org/record/v1/Record"/>
    &lt;/gx:source>
  &lt;/name>
  ...
&lt;/person>
</pre>

Citing Local Extracted Record Data
--------------------------------

### Scenario

A user has provided her own extracted record data that she cites as the source for the name of an ancestor in her pedigree.

### Model Description

Since the census record is extracted, a [GEDCOM X record entity](http://www.gedcomx.org/model/gxr_el_record.html) is available
to be cited. Since the record entity is local, it does not have a URI and therefore must be reference by its
local identifier. The conclusion person contains a [name conclusion](http://www.gedcomx.org/model/gxc_Name.html) that contains a list
of source references. One of those source references identifies the record being cited by a local reference.

### Example

**local record**

<pre class="prettyprint lang-xml">
&lt;record rdf:ID="abcdef"
    xmlns="http://gedcomx.org/record/v1/"
    xmlns:rdf="http://www.w3.org/1999/02/22-rdf-syntax-ns#">
  &lt;rdf:type rdf:resource="http://gedcomx.org/Census"/>
  ...
&lt;/record>
</pre>

**conclusion person**

<pre class="prettyprint lang-xml">
&lt;person xmlns="http://gedcomx.org/conclusion/v1/"
        xmlns:gx="http://gedcomx.org/"
        xmlns:rdf="http://www.w3.org/1999/02/22-rdf-syntax-ns#">
  ...
  &lt;name>
    ...
    &lt;gx:source rdf:resource="#abcdef">
      &lt;rdf:type rdf:resource="http://gedcomx.org/record/v1/Record"/>
    &lt;/gx:source>
  &lt;/name>
  ...
&lt;/person>
</pre>

Citing Online Sources That Do Not Carry Source Metadata
-------------------------------------------------------

### Scenario

A user cites a web page that contains information about her ancestor in order to support her conclusion about the
birth event of her ancestor.

### Model Description

Since the web page being cited does not supply its own source metadata, a description of the web page is provided
that provides the source metadata. The conclusion person contains an [fact conclusion](http://www.gedcomx.org/model/gxc_Fact.html)
that contains a list of source references. One of those source references identifies the web page being cited
via URL.

### Example

**source description**

<pre class="prettyprint lang-xml">
&lt;rdf:Description rdf:about="http://example.org/myancestor.html">
  &lt;rdf:type rdf:resource="http://purl.org/dc/dcmitype/Text"/>
  &lt;dcterms:title>Web Page About My Ancestor&lt;/dcterms:title>
  &lt;dcterms:format>text/html&lt;/dcterms:format>
  &lt;dcterms:bibliographicCitation>...&lt;/dcterms:bibliographicCitation>
  ...
&lt;/rdf:Description>
</pre>

**conclusion person**

<pre class="prettyprint lang-xml">
&lt;person xmlns="http://gedcomx.org/conclusion/v1/"
        xmlns:gx="http://gedcomx.org/"
        xmlns:rdf="http://www.w3.org/1999/02/22-rdf-syntax-ns#">
  ...
  &lt;fact>
    &lt;rdf:type rdf:resource="http://gedcomx.org/Birth"/>
    ...
    &lt;gx:source rdf:resource="http://example.org/myancestor.html">
      &lt;rdf:type rdf:resource="http://purl.org/dc/dcmitype/Text"/>
    &lt;/gx:source>
  &lt;/fact>
  ...
&lt;/person>
</pre>

Citing Physical Artifacts
-------------------------

### Scenario

A user cites a book that she got from the library (and therefore doesn't have an online presence) to support
her conclusion about the birth date of her ancestor.

### Model Description

Since the book being cited does not supply its own source metadata, a description of the book is provided
that provides the source metadata. The conclusion person contains an [fact conclusion](http://www.gedcomx.org/model/gxc_Fact.html)
that contains a list of source references. One of those source references identifies the description of the
book by id.

### Example

**source description**

<pre class="prettyprint lang-xml">
&lt;rdf:Description rdf:about="isbn:76543267890">
  &lt;rdf:type rdf:resource="http://purl.org/dc/dcmitype/Text"/>
  &lt;dcterms:title>Biography of ...&lt;/dcterms:title>
  &lt;dcterms:bibliographicCitation>...&lt;/dcterms:bibliographicCitation>
  ...
&lt;/rdf:Description>
</pre>

**conclusion person**

<pre class="prettyprint lang-xml">
&lt;person xmlns="http://gedcomx.org/conclusion/v1/"
        xmlns:gx="http://gedcomx.org/"
        xmlns:rdf="http://www.w3.org/1999/02/22-rdf-syntax-ns#">
  ...
  &lt;fact>
    &lt;rdf:type rdf:resource="http://gedcomx.org/Birth"/>
    ...
    &lt;gx:source rdf:resource="isbn:76543267890">
      &lt;rdf:type rdf:resource="http://purl.org/dc/dcmitype/Text"/>
    &lt;/gx:source>
  &lt;/event>
  ...
&lt;/fact>
</pre>

Citing Conclusions
------------------

### Scenario

A user cites a conclusion made by another user to support her own conclusions about her ancestor.

This scenario describes how the GEDCOM X model can be used to support the implementation of an [N-tiered evidence model
for genealogical data](https://github.com/FamilySearch/gedcomx/issues/72) in which "Person records can be quite
naturally organized into trees, with the Persons at the leaves of the trees coming from evidence, the Person at a root
being the current state of a genealogist’s conclusions about a real person, and Persons in the interior representing the
state of all intermediate conclusions a genealogist has made about constructing the current root Person from the
evidence Persons."

### Model Description

Conclusion persons are designed to be cited as evidence for other conclusions, and therefore, conclusions can
directly refer to other conclusions as evidence. The conclusion person contains a list of source references. One
of those source references identifies the other conclusion person being cited as a source.

### Example

**conclusion person being cited**

<pre class="prettyprint lang-xml">
&lt;person xmlns="http://gedcomx.org/conclusion/v1/"
        xmlns:gx="http://gedcomx.org/">
  &lt;gx:persistentId>http://familysearch.org/ark:/67890&lt;/gx:persistentId>
  ...
&lt;/person>
</pre>

**conclusion person**

<pre class="prettyprint lang-xml">
&lt;person xmlns="http://gedcomx.org/conclusion/v1/"
        xmlns:gx="http://gedcomx.org/"
        xmlns:rdf="http://www.w3.org/1999/02/22-rdf-syntax-ns#">
  ...
  &lt;gx:source rdf:resource="http://familysearch.org/ark:/67890"/>
  ...
&lt;/person>
</pre>
