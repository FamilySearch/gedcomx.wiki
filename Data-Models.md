The GEDCOM X data model is neatly partitioned to allow providers and consumers to focus on their specific needs without having
to swallow more than they need to. It is also in conformance to the
[[interface-segregation|http://en.wikipedia.org/wiki/Interface_segregation_principle]] design principle,
contributing to the standard being robust and decoupled, thus easier to refactor, change, consume, and implement.

Each model is defined within a specific namespace, and defines a set of data types, which may reference data types defined in other
models, creating a dependency from one model to another. Each model depends on a set of models, and models may also be reusable across other
models.

*   [[Record Model]]

    The record model defines genealogical data as is transcribed (i.e. indexed) from an artifact.

*   [[Conclusion Model]]

    The conclusion model defines genealogical conclusion data, such as would be used to build a pedigree.

*   [[Metadata Model]]

    The metadata model formalizes the mechanism for describing genealogical resources using common metadata standards
    like [RDF](http://www.w3.org/TR/2004/REC-rdf-primer-20040210/) and [Dublin Core](http://dublincore.org/).
    Note that the specifications defining the metadata model are industry standards defined by separate standards bodies
    and not by GEDCOM X.