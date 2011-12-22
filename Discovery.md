Discovery
---------
Discovery is the process where machines negotiate how to interact with each other. Discovery not only implies "tell me how to talk to you" but also "tell me what you can talk about". Discovery is an inherently application-level concept, so it's usefulness is limited outside the definition of a Web service API. GEDCOM X [defines a discovery resource](rs/Discovery_resource.html) that leverages the following standards:

### Extensible Resource Descriptor (XRD) Version 1.0 ###

The [XRD 1.0 Specification](http://docs.oasis-open.org/xri/xrd/v1.0/xrd-1.0.html) defines a simple generic format for describing resources. Resource descriptor documents provide machine-readable information about resources (resource metadata) for the purpose of promoting interoperability. They also assist in interacting with unknown resources that support known interfaces. 


### Well Known Uniform Resource Identifiers (URI) ###

Defines a path prefix for "well-known locations", "/.well-known/", in selected Uniform Resource Identifier (URI) schemes. For more details see [Well Known Specification](http://tools.ietf.org/html/rfc5785).


### Web Host Metadata ###

Defines a lightweight metadata document format for describing hosts (thus the name "host-meta"), intended for use by web-based protocols. This document also registers the well-known URI suffix "host-meta" in the Well-Known URI Registry established by [RFC5785]. For more information see [Web Host Metadata Specification](http://tools.ietf.org/html/draft-hammer-hostmeta).

