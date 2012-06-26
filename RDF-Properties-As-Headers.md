This document describes how GEDCOM X specifies that RDF properties be specified in generic name-value headers, e.g.
MIME headers and HTTP headers.

Supplying RDF properties in headers allows for resource metadata to be bundled with a representation of the
resource in a single unit. For example, an image of a census record can be supplied with headers that define
the title, publication date, bibliographic citation, etc. of the census record.

Supplying RDF properties in headers also provides support for consumers of a file or Web resource to get a
summary of the information that is contained in the resource. An HTTP client, for example, might request
just the headers of a resource (using the HTTP `HEAD` operation) and learn that the resource is an image of a
census record with a supplied title, publication date, bibliographic citation, etc. without having to download
the full image. Processors of GEDCOM X files might learn the same thing about a compressed entry in the file
without having to uncompress it and parse its contents.

The Link Header
---------------

GEDCOM X uses the "Link" header as defined by [RFC 5988](http://tools.ietf.org/html/rfc5988) to apply RDF
properties to a resource. The value of the [Link Relation Type](http://tools.ietf.org/html/rfc5988#section-5.3)
provides the identifier for the RDF property. The [Target IRI](http://tools.ietf.org/html/rfc5988#section-5.1) provides
the value of the property. The [Context IRI](http://tools.ietf.org/html/rfc5988#section-5.2) may also be supplied
to specify a fragment of the resource to which the property applies.

When the value of an RDF property is a literal value (i.e. not an IRI) the `data:` URI scheme is used to supply
the literal value per [RFC 2397](http://tools.ietf.org/html/rfc2397).

### Example: Supplying RDF Metadata With an Image ###

The following headers are an example of how the `Link` header can be used to supply metadata about an image
before the image is fully read.

```
Content-Type: image/jpeg
Link: <data:,1860%20U.S.%20census>; rel="http://purl.org/dc/terms/title"
Link: <data:,Tioga%20County,%20Pennsylvania>; rel="http://purl.org/dc/terms/spatial"
```

### Example: Summarizing a Source Description ###

The following headers might be supplied for a _description_ of a census image.

```
Content-Type: application/rdf+xml
Link: <http://censusimages.com/12345>; rel="http://www.w3.org/1999/02/22-rdf-syntax-ns#about"
```