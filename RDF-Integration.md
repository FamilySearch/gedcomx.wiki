* [[General Developers Guide|Developers Guide]]
* [[Metadata Model]]
* [RDF Model](http://www.gedcomx.org/model/rdf.html)
* [RDF Primer](http://www.w3.org/TR/2004/REC-rdf-primer-20040210/)
* [RDFa Primer](http://www.w3.org/TR/2008/WD-xhtml-rdfa-primer-20080620/)
* [Dublin Core Terms Model](http://www.gedcomx.org/model/dcterms.html)
* [Dublin Core Types Model](http://www.gedcomx.org/model/dctypes.html)
* [FOAF](http://www.foaf-project.org/)

Introduction
------------

This document explains how the GEDCOM X model integrates into the 
[Resource Description Framework (RDF)](http://www.w3.org/TR/2004/REC-rdf-primer-20040210/). By providing support for
RDF, GEDCOM X gains some notable benefits, including:

* assurance of conformance to industry-accepted standards
* a standard way to reference and describe resources
* compatibility with known standards for describing physical and digital artifacts via [Dublin Core](http://dublincore.org/)
* compatibility with known standards for describing users and organizations via [FOAF](http://www.foaf-project.org/)
* a standard way to embed (genealogical) data into web pages through [RDFa](http://www.w3.org/TR/rdfa-in-html/)
* automatic compliance with powerful tools built to analyze the [semantic web](http://en.wikipedia.org/wiki/Semantic_web)

Resources Describing Resources
------------------------------

As specified by RDF, resources can be identified by a URI and can be _described_ by other resources. Descriptions can 
be provided of books, animals, places, events, and organizations. In fact, the resources defined by GEDCOM X are really
just _descriptions_ of "real-world" genealogical resources such as ancestors, relationships, records, and collections.
Note that a description of a resource is, in and of itself, a real resource that can be long-lived and persistent.

Descriptions can also be provided of other descriptions. For example, a relevant description of a GEDCOM X record (which
describes a "real-world" record) would be when the record was created, who created it, when it was last modified, and how it
has changed since it was first created. Note the important difference between the description of the GEDCOM X record and
the "real-world" record that the GEDCOM X record describes; a description of the "real-world" record would state a different
publication date than the description of the GEDCOM X record.

In RDF, descriptions are grouped into a "metadata bundle". Each description may have an id (so it can be described) and a
URI reference to the resource that it is describing. When representing RDF using XML, the bundle is represented as an
`rdf:RDF` element which contains `rdf:Description` elements, possibly having an `rdf:ID` attribute that specifies the id
of the description and an `rdf:about` attribute that specifies the URI of the resource being described:

<pre class="prettyprint lang-xml">
&lt;rdf:RDF xmlns:rdf="http://www.w3.org/1999/02/22-rdf-syntax-ns#">
  &lt;rdf:Description rdf:ID="..." rdf:about="...">
    ...
  &lt;/rdf:Description>
  &lt;rdf:Description rdf:ID="..." rdf:about="...">
    ...
  &lt;/rdf:Description>
  &lt;rdf:Description rdf:ID="..." rdf:about="...">
    ...
  &lt;/rdf:Description>
  ...
&lt;/rdf:RDF>
</pre>

GEDCOM X RDF Schema Definitions
-------------------------------

The GEDCOM X model fits within RDF and supplies [RDF Schema](http://www.w3.org/TR/rdf-schema/) definitions for its 
core mdoels, e.g. [common](http://www.gedcomx.org/model/gx.rdf.xml), [record](http://www.gedcomx.org/model/gxr.rdf.xml), and
[conclusion](http://www.gedcomx.org/model/gxc.rdf.xml)). The definitions of the GEDCOM X classes and properties provide the
context for understanding how genealogical data is understood semantically by computers. By supplying the RDF Schema 
definitions together with the [XML Schema](http://www.w3.org/XML/Schema) definitions, the GEDCOM X model is clear and 
well-defined.

An RDF Schema definition supplies the types of resources that are being described (i.e. "classes") and the "properties"
that are used to describe them. This allows automated processes to "understand" the descriptions of resources. For
example, the [RDF Schema definition for the GEDCOM X record model](http://www.gedcomx.org/model/gxr.rdf.xml) defines a class for a record
identified by the URI `http://gedcomx.org/record/v1/Record` an a property identified by `http://gedcomx.org/record/v1/persona`
that supplies a persona in the record. So the RDF Schema (which is itself a description) describes data that might
be supplied like this:

<pre class="prettyprint lang-xml">
&lt;rdf:RDF xmlns:rdf="http://www.w3.org/1999/02/22-rdf-syntax-ns#"
         xmlns:gxr="http://gedcomx.org/record/v1/">
  &lt;rdf:Description rdf:ID="KHGK-JMV">
    &lt;rdf:type rdf:resource="http://gedcomx.org/record/v1/Record"/>
    &lt;gxr:persona>
      ...
    &lt;/gxr:persona>
    ...
  &lt;/rdf:Description>
&lt;/rdf:RDF>
</pre>

### The Model RDF Schemas
* [Common Model](http://www.gedcomx.org/model/gx.rdf.xml)
* [Record Model](http://www.gedcomx.org/model/gxr.rdf.xml)
* [Conclusion Model](http://www.gedcomx.org/model/gxc.rdf.xml)

GEDCOM X RDF Description Elements
---------------------------------

For each GEDCOM X model that supplies an RDF Schema definition, the elements of that model can
be used as RDF description elements. For example, the following two metadata bundles are semantically identical:

<pre class="prettyprint lang-xml">
&lt;rdf:RDF xmlns:rdf="http://www.w3.org/1999/02/22-rdf-syntax-ns#"
         xmlns:gx="http://gedcomx.org/"
         xmlns:gxr="http://gedcomx.org/record/v1/">
  &lt;rdf:Description rdf:ID="KHGK-JMV">
    &lt;rdf:type rdf:resource="http://gedcomx.org/record/v1/Record"/>
    &lt;gx:persistentId>https://familysearch.org/pal:/MM9.1.r/KHGK-JMV&lt;/gx:persistentId>
    &lt;gxr:persona>
      ...
    &lt;/gxr:persona>
    ...
  &lt;/rdf:Description>
&lt;/rdf:RDF>
</pre>

<pre class="prettyprint lang-xml">
&lt;rdf:RDF xmlns:rdf="http://www.w3.org/1999/02/22-rdf-syntax-ns#"
            xmlns:gx="http://gedcomx.org/"
            xmlns:gxr="http://gedcomx.org/record/v1/">
  &lt;gxr:record rdf:ID="KHGK-JMV">
    &lt;gx:persistentId>https://familysearch.org/ark:/MM9.1.r/KHGK-JMV&lt;/gx:persistentId>
    ...
  &lt;/gxr:record>

&lt;/rdf:RDF>
</pre>

Broadening the Scope
--------------------

Because of it's support for RDF integration, GEDCOM X can leverage other RDF Schema definitions that are provided
by well-known standards bodies. Among the most relevant to the world of genealogy are the
[Dublin Core Metadata Initiative](http://dublincore.org/), which provides schema definitions for describing
resources that are published, and the [Friend of a Friend Project](http://www.foaf-project.org/) which describes
users and organizations that can contribute data.

For example, consider the following metadata bundle that describes a record, it's collection and the image
from which that record was extracted:

<pre class="prettyprint lang-xml">
&lt;rdf:RDF xmlns:rdf="http://www.w3.org/1999/02/22-rdf-syntax-ns#"
         xmlns:dcterms="http://purl.org/dc/dcmitype/"
         xmlns:gx="http://gedcomx.org/"
         xmlns:gxr="http://gedcomx.org/record/v1/">
  &lt;gxr:record rdf:ID="KHGK-JMV">
    &lt;gxr:collection rdf:resource="https://familysearch.org/collection/12345"/>
    ...
    &lt;gx:source rdf:resource="https://familysearch.org/records/1880-census-page5678.jpg"/>
    ...
  &lt;/gxr:record>

  &lt;!-- the following description is "about" collection 12345, 
          which is the collection referenced by the record above. -->
  &lt;rdf:Description rdf:about="https://familysearch.org/collection/12345">
    &lt;rdf:type rdf:resource="http://purl.org/dc/dcmitype/Collection"/>
    &lt;dcterms:title>1880 Census&lt;/dcterms:title>
    &lt;dcterms:description>...&lt;/dcterms:description>
    &lt;dcterms:publisher>...&lt;/dcterms:publisher>
    ...
  &lt;/rdf:Description>

  &lt;!-- the following description is "about" image "1880-census-page5678.jpg", 
          which is the image from which the record above was indexed. -->
  &lt;rdf:Description rdf:about="https://familysearch.org/records/1880-census-page5678.jpg">
    &lt;rdf:type rdf:resource="http://purl.org/dc/dcmitype/Image"/>
    &lt;dcterms:title>1880 Census, Page 5678, Digital Image&lt;/dcterms:title>
    &lt;dcterms:format>image/jpeg&lt;/dcterms:format>
    ...
  &lt;/rdf:Description>
&lt;/rdf:RDF>
</pre>

Semantic Markup for WWW Pages
----------------------------

There is a _ton_ of genealogical information available on the World Wide Web in the form of HTML
pages. By defining RDF Schema definitions for its data, GEDCOM X provides the means by which 
the pieces of genealogical data within those web pages can be identified and processed semantically
by automated agents (e.g. search engines).

The mechanism by which this "semantic markup" is applied is [RDFa](http://www.w3.org/TR/2008/WD-xhtml-rdfa-primer-20080620/).

Consider the following HTML snippet which supplies the obituary for an ancestor and applies
semantic markup:

<pre class="prettyprint lang-xml">
&lt;div typeof="gxc:Person" xmlns:gxc="http://gedcomx.org/conclusion/v1/" xmlns:gx="http://gedcomx.org/">
  &lt;h1 property="gxc:name">&lt;span property="gxc:primaryForm">&lt;span property="gxc:fullText">Alma Heaton&lt;/span>&lt;/span>&lt;/h1>

  &lt;p property="gxc:name" typeof="gx:AlsoKnownAs">
    "&lt;span property="gxc:primaryForm">&lt;span property="gxc:fullText">Professor of Fun&lt;/span>&lt;/span>"
  &lt;/p>

  &lt;p>Alma Heaton, age 88, &lt;span property="gxc:fact" typeof="gx:Death">graduated from this life on &lt;span property="gxc:date">Wednesday,
  &lt;span property="gxc:original">October 30, 2002&lt;/span>&lt;/span>&lt;/span>.&lt;/p>

  &lt;p>&lt;span property="gxc:fact" typeof="gx:Birth">He was born &lt;span property="gxc:date">on &lt;span property="gxc:original">June 18, 1914&lt;/span>&lt;/span>
  in &lt;span property="gxc:place">&lt;span property="gxc:original">Kanab, Utah&lt;/span>&lt;/span>&lt;/span> to 
  &lt;a rel="father" href="https://familysearch.org/pal:/MM9.1.p/MMMM-MM9">Israel H.&lt;/a> and 
  &lt;a rel="mother" href="https://familysearch.org/pal:/MM9.1.p/MMMM-MMC">Charlotte Cox Heaton&lt;/a>. He served a mission in Canada 
  from 1935-36. Alma served in the Army during World War II. &lt;span typeof="gxc:Relationship">He married 
  &lt;a rel="spouse" href="https://familysearch.org/pal:/MM9.1.p/MMMM-MM5">Marie Bishop&lt;/a> 
  &lt;span property="gxc:fact" typeof="gxc:marriage">on &lt;span property="gxc:date">&lt;span property="gxc:original">April 13, 1943&lt;/span>&lt;/span>
  in the &lt;span property="gxc:place">&lt;span property="gxc:original">Salt Lake Temple&lt;/span>&lt;/span>.&lt;/span>&lt;/span> He developed an early love 
  of dancing in his youth and after being discharged ...&lt;/p>

  ...
&lt;/div>
</pre>

Note that not all semantic markup was applied in the above example. The GEDCOM X model defines properties for
age, missionary service, military service, etc. that are not applied above.
