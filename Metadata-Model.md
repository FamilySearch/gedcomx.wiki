* [[General Developers Guide|Developers Guide]]
* [[GEDCOM X RDF Integration|RDF Integration]]
* [RDF Namespace](namespaces/rdf.html)
* [RDF Primer](http://www.w3.org/TR/2004/REC-rdf-primer-20040210/#rdfxml)
* [Dublin Core Terms Namespace](namespaces/dcterms.html)
* [Dublin Core Types Namespace](namespaces/dctypes.html)
* [[Code]]

Introduction
------------

The GEDCOM X metadata model provides the data structures that are used for describing genealogical resources using common metadata
standards like [RDF](http://www.w3.org/TR/2004/REC-rdf-primer-20040210/#rdfxml) and [Dublin Core](http://dublincore.org/). The
metadata model is a formalization of the common industry standards for publishing and consuming resource metadata. By supplying these
data definitions, the metadata model provides a standard association mechanism and it also ensures conformance to well-established
industry principles and practices. Note that the specifications defining the metadata model are industry standards defined by separate
standards bodies and not by GEDCOM X.

#### Open Issues ####

The open issues for the metadata model are managed on the [GitHub issue tracker](https://github.com/FamilySearch/gedcomx/issues?labels=metadata&state=open)

The RDF Metadata Bundle
-----------------------

In accordance with the [RDF specification](http://www.w3.org/TR/2004/REC-rdf-primer-20040210/#rdfxml), the basic entity for
describing resources is the [rdf:RDF](namespaces/rdf_el_RDF.html) element, which we'll refer to as the "RDF Metadata Bundle".
The metadata bundle contains a list of [rdf descriptions](namespaces/rdf_RDFMetadata.html) of resources and a list of
custom (i.e. non-RDF) description elements, such as a [GEDCOM X Record Element](namespaces/gxr_el_record.html).

It's important to note that __there can be multiple descriptions of the same resource__. Each description identifies the resource
being described using a URI. In the case of an [rdf description](namespaces/rdf_RDFMetadata.html), the URI is specified with the
`rdf:about` attribute. In the case of GEDCOM X-defined elements, the URI of the resource being described is also specified
with an `rdf:about` attribute.

The Dublin Core Metadata Description
------------------------------------

The [Dublin Core Metadata Description](namespaces/dcterms_dublinCoreMetadata.html) is the primary structure that is used to
describe genealogical resources. This description is defined by the document
[Expressing Dublin Core metadata using the Resource Description Framework](http://dublincore.org/documents/dc-rdf/) and
[Expressing Simple Dublin Core in RDF/XML](http://dublincore.org/documents/dcmes-xml/).

The [DC Description](namespaces/dcterms_dublinCoreMetadata.html) provides elements for each of the
[Dublin Core Terms](http://dublincore.org/documents/dcmi-terms/). Consistent with the pattern, descriptions use URIs to
refer to other resources, including descriptions that are included in the same metadata bundle.

GEDCOM X Metadata Descriptions
------------------------------

The core GEDCOM X namespaces ([types](namespaces/gxt.html), [common](namespaces/gx.html), [record](namespaces/gxr.html), 
and [conclusion](namespaces/gxc.html)) each supply an [RDF Schema](http://www.w3.org/TR/rdf-schema/) document that defines
the RDF model for that namespace. By defining the RDF model for GEDCOM X resources, genealogical data can be represented
as RDF descriptions that can be bundled in an RDF Metadata Bundle. The element of each top-level resource can be used
as a "shortcut" to define a description without explicitly specifying its type. For example, the following two metadata
bundles are semantically identical:

<pre class="prettyprint lang-xml">
&lt;rdf:RDF xmlns:rdf="http://www.w3.org/1999/02/22-rdf-syntax-ns#"
            xmlns:gxr="http://gedcomx.org/record/v1/"&gt;
  &lt;rdf:Description rdf:ID="12345"&gt;
    &lt;rdf:type rdf:resource="http://gedcomx.org/record/v1/Record"/&gt;
    ...
  &lt;/rdf:Description&gt;
&lt;/rdf:RDF&gt;
</pre>

<pre class="prettyprint lang-xml">
&lt;rdf:RDF xmlns:rdf="http://www.w3.org/1999/02/22-rdf-syntax-ns#"
            xmlns:gxr="http://gedcomx.org/record/v1/"&gt;
  &lt;gxr:record rdf:ID="12345"&gt;
    ...
  &lt;/gxr:record&gt;

&lt;/rdf:RDF&gt;
</pre>

For details about each top-level resource, see it's [associated documentation](namespaces/index.html).







