The GEDCOM X domain is neatly partitioned to allow providers and consumers to focus on their specific needs without having
to swallow more than they need to. It is also in conformance to the
[[interface-segregation|http://en.wikipedia.org/wiki/Interface_segregation_principle]] design principle,
contributing to the standard being robust and decoupled, thus easier to refactor, change, consume, and implement.

*   [[Record Model]]

    The record model defines genealogical data as is transcribed (i.e. extracted) from an artifact.

*   [[Conclusion Model]]

    The conclusion model defines genealogical conclusion data, such as would be used to build a pedigree.

*   [[Metadata Model]]

    The metadata model formalizes the mechanism for _describing_ genealogical resources using common metadata standards
    like [Dublin Core](http://dublincore.org/) and [FOAF](http://www.foaf-project.org/). Note that the specifications defining the
    metadata model are industry standards defined by separate standards bodies and not by GEDCOM X.