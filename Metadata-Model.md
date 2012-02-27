* [[General Developers Guide|Developers Guide]]
* [[GEDCOM X RDF Integration|RDF Integration]]
* [RDF Elements and Types](http://www.gedcomx.org/model/rdf.html)
* [RDF Primer](http://www.w3.org/TR/2004/REC-rdf-primer-20040210/)
* [Dublin Core Elements and Types](http://www.gedcomx.org/model/dcterms.html)
* [[Code]]

Introduction
------------

The GEDCOM X metadata model provides the data structures that are used for describing genealogical resources using common metadata
standards like [RDF](http://www.w3.org/TR/2004/REC-rdf-primer-20040210/), [Dublin Core](http://dublincore.org/), and
[FOAF](http://xmlns.com/foaf/spec/). The metadata model is a formalization of the common industry standards for publishing and consuming
resource metadata. By supplying these data definitions, the metadata model provides a standard association mechanism and it also ensures
conformance to well-established industry principles and practices. Note that the specifications defining the metadata model are
industry standards defined by separate standards bodies and not by GEDCOM X.

#### Open Issues ####

The open issues for the metadata model are managed on the [GitHub issue tracker](https://github.com/FamilySearch/gedcomx/issues?labels=metadata&state=open)

Contributors
------------

Contributors in GEDCOM X are described by their metadata using the [FOAF Vocabulary](http://xmlns.com/foaf/spec/). A
GEDCOM X contributor is an instance of a [FOAF Agent](http://www.gedcomx.org/model/foaf_Agent.html), most likely a
[FOAF Person](http://www.gedcomx.org/model/foaf_el_Person.html) or a [FOAF Organization](http://www.gedcomx.org/model/foaf_el_Organization.html).

The Dublin Core Metadata Description
------------------------------------

The [Dublin Core Metadata Description](http://www.gedcomx.org/model/dcterms_Description.html) is the primary structure that is used to
describe genealogical resources. This description is defined by the document
[Expressing Dublin Core metadata using the Resource Description Framework](http://dublincore.org/documents/dc-rdf/) and
[Expressing Simple Dublin Core in RDF/XML](http://dublincore.org/documents/dcmes-xml/).

The [DC Description](http://www.gedcomx.org/model/dcterms_Description.html) provides elements for each of the
[Dublin Core Terms](http://dublincore.org/documents/dcmi-terms/). Consistent with the pattern, descriptions use URIs to
refer to other resources, including descriptions that are included in the same metadata bundle.

GEDCOM X Metadata Descriptions
------------------------------

The core GEDCOM X models ([common](http://www.gedcomx.org/model/gx.html), [record](http://www.gedcomx.org/model/gxr.html),
and [conclusion](http://www.gedcomx.org/model/gxc.html)) each supply an [RDF Schema](http://www.w3.org/TR/rdf-schema/) document that defines
the RDF schema for that model. By supplying the RDF schema for GEDCOM X resources, genealogical data can be represented
as RDF descriptions that can be bundled in an RDF Metadata Bundle. The element of each top-level resource can be used
as a "shortcut" to define a description without explicitly specifying its type. For example, the following two metadata
bundles are semantically identical:

<pre class="prettyprint lang-xml">
&lt;rdf:RDF xmlns:rdf="http://www.w3.org/1999/02/22-rdf-syntax-ns#">
  &lt;rdf:Description rdf:ID="12345">
    &lt;rdf:type rdf:resource="http://gedcomx.org/record/v1/Record"/>
    ...
  &lt;/rdf:Description>
&lt;/rdf:RDF>
</pre>

<pre class="prettyprint lang-xml">
&lt;rdf:RDF xmlns:rdf="http://www.w3.org/1999/02/22-rdf-syntax-ns#"
            xmlns:gxr="http://gedcomx.org/record/v1/">
  &lt;gxr:record rdf:ID="12345">
    ...
  &lt;/gxr:record>

&lt;/rdf:RDF>
</pre>

For details about each entity, see it's [associated documentation](http://www.gedcomx.org/model/index.html).







