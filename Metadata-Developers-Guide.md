* [[General Developers Guide|Developers Guide]]
* [[Metadata Profile]]
* [RDF Namespace](namespaces/rdf.html)
* [RDF Primer](http://www.w3.org/TR/2004/REC-rdf-primer-20040210/#rdfxml)
* [Dublin Core Terms Namespace](namespaces/dcterms.html)
* [Dublin Core Types Namespace](namespaces/dctypes.html)
* [Dublin Core
* [[Code]]

Introduction
------------

The GEDCOM X metadata model provides the data structures that are used for describing genealogical resources using common metadata
standards like [RDF](http://www.w3.org/TR/2004/REC-rdf-primer-20040210/#rdfxml) and [Dublin Core](http://dublincore.org/). The
metadata model is used as a bridge between the standard structured genealogical data and the most common industry standards for publishing
and consuming resource metadata. By supplying these data definitions, the metadata model provides a standard association mechanism and
it also ensures conformance to well-established industry principles and practices.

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

todo: provide an example showing a metadata bundle with record data and rdf metadata describing the same resource and how they're correlated.

The Dublin Core Metadata Description
------------------------------------

The [Dublin Core Metadata Description](namespaces/dcterms_dublinCoreMetadata.html) is the primary structure that is used to
describe genealogical resources. This description is defined by the document
[Expressing Dublin Core metadata using the Resource Description Framework](http://dublincore.org/documents/dc-rdf/) and
[Expressing Simple Dublin Core in RDF/XML](http://dublincore.org/documents/dcmes-xml/).

The [DC Description](namespaces/dcterms_dublinCoreMetadata.html) provides elements for each of the
[Dublin Core Terms](http://dublincore.org/documents/dcmi-terms/). Consistent with the pattern, descriptions use URIs to
refer to other resources, including descriptions that are included in the same metadata bundle.