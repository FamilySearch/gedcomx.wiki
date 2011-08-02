GEDCOM X is separated into different profiles based on a specific set of well-defined requirements and use cases. This
allows providers and consumers to focus on their specific needs without having to swallow more than they need to. It is also
in conformance to the [[interface-segregation|http://en.wikipedia.org/wiki/Interface_segregation_principle]] design principle,
contributing to the standard being robust and decoupled, thus easier to refactor, change, consume, and implement.

To define each profile, the GEDCOM X domain model is separated into different [namespaces](namespaces/index.html). Each namespace
defines a set of data types, which may reference data types defined in other namespaces, creating a dependency from one
namespace to another. Each profile depends on a set of namespaces, and namespaces may also be reusable across profiles.

*   [[Record Profile]]

    The record profile models genealogical data as is transcribed (i.e. indexed) from an artifact.

*   [[Source Profile]]

    The source profile defines the model for describing and referencing genealogical sources in a clear and consistent way.

*   [[Metadata Profile]]

    The metadata profile defines the model for describing genealogical resources using common metadata standards
    like [RDF](http://www.w3.org/TR/2004/REC-rdf-primer-20040210/#rdfxml) and [Dublin Core](http://dublincore.org/).

*   [[Conclusion Profile]]

    The conclusion profile models genealogical conclusion data.