## Notice

This document is considered as a research note and does not necessarily reflect current thinking and decisions. It was preserved
for historical purposes.

# Abandoned File Format

This document contains the original proposal for the GEDCOM X file format. This proposal has been abandoned 
in favor of the [[current specification|File Format]].

# Reasons for Abandonment

* Imposition of inefficient reading and writing processes because MIME doesn't support efficient byte-offset 
  indexes and selective reading and writing of the file. If, for example, only a specific part of the document
  is needed, a consumer of the document would have to parse the whole file, line by line, until that part is found. 
* Difficult to split the file up into logical parts that can be processed concurrently or asynchronously by multiple
  threads.
* The current proposal addresses the above concerns but is still manageable by standard, universally-installed
  tools.

Introduction
------------

This document defines the GEDCOM X File Format, which is the means by which genealogical data is (1) stored as
a file on a file system and (2) exchanged in bulk.

The File Format is designed to be robust and flexible enough to be able to encode a broad set of types of
genealogical data, including [model](https://github.com/FamilySearch/gedcomx/blob/master/specifications/conceptual-model-specification.md)
data and binary data like images, audio, or video files. Extensibility to the File Format is also provided, allowing
for future (or otherwise unrecognized) types of genealogical data to be included in the file.

The GEDCOM X File Format is an extension of the [[Multipurpose Internet Mail Extensions|http://en.wikipedia.org/wiki/MIME]]
(MIME) standard as specified by [[RFC 2045|http://tools.ietf.org/html/rfc2045]]. This allows files to be reasonably
readable via a text editor and removes a lot of obstructions to implementation because developers can leverage a large
set of well-established libraries that are already written for every platform to read and write MIME-formatted files.

### Registration Information ###

The following information is supplied according to [[RFC 1590, Appendix A|http://tools.ietf.org/html/rfc1590#appendix-A]]
to provide the means by which GEDCOM X File Format data is identified as a subtype of the
[[Multipart Media Type|http://tools.ietf.org/html/rfc2046#section-5.1]] as defined by [[RFC 2046|http://tools.ietf.org/html/rfc2046]].

 Item | Value
------|-------
Media Type name: | multipart
Media subtype name: | x-gedcom-v1
Required parameters: | (none)
Optional parameters: | n/a
Encoding considerations: | Multipart content-types cannot have encodings.
Security considerations: | n/a
Published specification: | [[GEDCOM X File Format|File Format]] (this document).
Person & email address to contact for further information: | Ryan Heaton, heatonra@familysearch.org

### Example ###

The following is the contents of an example instance of a GEDCOM X File:

```
MIME-Version: 1.0
Content-Type: multipart/x-gedcom-v1;boundary=Boundary_2_404343994_1311786181077

--Boundary_2_404343994_1311786181077
Content-ID: <32da4363-0c38-4d65-92dc-f5209d35f91b>
Content-Type: application/x-gedcom-conclusion-v1+xml

<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
<person id="32da4363-0c38-4d65-92dc-f5209d35f91b"
        xmlns="http://gedcomx.org/conclusion/v1"
        xmlns:gx="http://gedcomx.org/v1"
        xmlns:rdf="http://www.w3.org/1999/02/22-rdf-syntax-ns#">
  <persistentId>https://familysearch.org/pal:/MM9.1.p/KHGK-JMV</persistentId>
  <name>
    <primaryForm>
      <fullText>Alma Heaton</fullText>
    </primaryForm>
  </name>
  <!-- cite the image as a source for this person-->
  <gx:source rdf:resource="cid:7cb588d7-7367-4cdf-aaa7-c2b5d0ad4ec2"/>
</person>

--Boundary_2_404343994_1311786181077
Content-ID: <37d25f3d-1323-4686-9913-c336b27d8d16>
Content-Type: application/x-gedcom-conclusion-v1+xml

<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
<person id="37d25f3d-1323-4686-9913-c336b27d8d16"
        xmlns="http://gedcomx.org/conclusion/v1">
    <persistentId>https://familysearch.org/pal:/MM9.1.p/KHGK-JMW</persistentId>
    <name>
      <primaryForm>
        <fullText>Marie Bishop</fullText>
      </primaryForm>
    </name>
</person>

--Boundary_2_404343994_1311786181077
Content-ID: <31a945bc-3185-41d6-b90d-ba035a13fb6f>
Content-Type: application/x-gedcom-conclusion-v1+xml

<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
<relationship id="31a945bc-3185-41d6-b90d-ba035a13fb6f" type="gx:Couple"
                  xmlns="http://gedcomx.org/conclusion/v1"
                  xmlns:rdf="http://www.w3.org/1999/02/22-rdf-syntax-ns#"
                  xmlns:gx="http://gedcomx.org/">
    <!-- relationship coupling Alma and Marie -->
    <person1 rdf:resource="cid:32da4363-0c38-4d65-92dc-f5209d35f91b"/>
    <person2 rdf:resource="cid:37d25f3d-1323-4686-9913-c336b27d8d16"/>
</relationship>

--Boundary_2_404343994_1311786181077
Content-ID: <7cb588d7-7367-4cdf-aaa7-c2b5d0ad4ec2>
Content-Type: image/png

(binary data for the image here)

--Boundary_2_404343994_1311786181077--
```

Definition and Conventions
--------------------------

The GEDCOM X File Format is an extension of the [[Multipurpose Internet Mail Extensions|http://en.wikipedia.org/wiki/MIME]]
(MIME) standard as specified by [[RFC 2045|http://tools.ietf.org/html/rfc2045]]. The value of the `Content-Type` header field
*must* be `multipart/x-gedcom-v1` and, as specified by [[RFC 2046|http://tools.ietf.org/html/rfc2046#section-5]], a `boundary`
parameter *must* be provided to define the boundaries of the body parts.

Each body part supplies a representation of a GEDCOM X entity such as a root element or an image. The media type of the entity
is supplied via the `Content-Type` header. Note that the default media type according to
[[RFC 2045 Section 5.2|http://tools.ietf.org/html/rfc2045#section-5.2]] is "text/plain; charset=us-ascii". Note also that each
GEDCOM X model defines the media types (XML or JSON) for its root elements.

Each body part *must* provide a `Content-ID` header field as defined by [[RFC 2045 Section 7|http://tools.ietf.org/html/rfc2045#section-7]]
to provide the means whereby the entities are identified and referenced by other entities.

The `Content-Encoding` header field *may* be used as defined by [[RFC 2616 Section 14.11|http://tools.ietf.org/html/rfc2616#section-14.11]]
to allow a body part to be compressed without losing the identity of its underlying media type. The `Content-Transfer-Encoding` header field
*may* be used to define the transfer encoding of the data, but processors *must* be able to support raw (unencoded) binary content.

### Entity References ###

GEDCOM X Entities are referenced via [[URI|http://en.wikipedia.org/wiki/Uniform_Resource_Identifier]]. When the URI is an absolute URI, its
scheme is used to locate the entity. GEDCOM X File Format processors *must* support the `cid:` scheme as defined by
[[RFC 2111|http://tools.ietf.org/html/rfc2111]] to be able to resolve references to entities within the scope of the document.

The resolution mechanism of other URI schemes is defined by their respective definition documents. The resolution of relative URIs is defined
by the semantics of the representation of each entity. For example, a GEDCOM X [Person Element](http://www.gedcomx.org/gxr_el_person.html) defines
the notion of an id that can be assigned to a person, and references to that person may leverage that id via relative URI. To optimize
compatibility and processing efficiency, writers *may* consider setting the id of the entity to be the value of the `Content-ID` of the
body part in which the entity is supplied.

The following example illustrates three different, valid entity references within a GEDCOM X File. The example defines two GEDCOM X
[Person Elements](http://www.gedcomx.org/gxc_el_person.html) that each reference the same source description via different URIs.

```
MIME-Version: 1.0
Content-Type: multipart/x-gedcom-v1;boundary=Boundary_2_404343994_1311786181077

--Boundary_2_404343994_1311786181077
Content-ID: <923ed09a-2ef7-4269-8729-01dfd8c75ab5>
Content-Type: application/rdf+xml

<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
<rdf:Description rdf:ID="12345"
                 rdf:about="isbn:9780806317816"
                 xmlns:dc="http://purl.org/dc/terms/"
                 xmlns:rdf="http://www.w3.org/1999/02/22-rdf-syntax-ns#">
  ...
  <dc:title>Evidence Explained: Citing History Sources from Artifacts to Cyberspace</dc:title>
  ...
</rdf:Description>

--Boundary_2_404343994_1311786181077
Content-ID: <32da4363-0c38-4d65-92dc-f5209d35f91b>
Content-Type: application/x-gedcom-conclusion-v1+xml

<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
<person rdf:ID="32da4363-0c38-4d65-92dc-f5209d35f91b"
        xmlns="http://gedcomx.org/conclusion/v1"
        xmlns:rdf="http://www.w3.org/1999/02/22-rdf-syntax-ns#">
  <name>
    <primaryForm>
      <fullText>Alma Heaton</fullText>
    </primaryForm>
  </name>
  <source rdf:resource="isbn:9780806317816">
    <!-- reference a description of the source for this person via content id-->
    <description rdf:resource="cid:923ed09a-2ef7-4269-8729-01dfd8c75ab5"/>
  </source>
</person>

--Boundary_2_404343994_1311786181077
Content-ID: <32da4363-0c38-4d65-92dc-f5209d35f91b>
Content-Type: application/x-gedcom-conclusion-v1+xml

<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
<person rdf:ID="32da4363-0c38-4d65-92dc-f5209d35f91b"
        xmlns="http://gedcomx.org/conclusion/v1"
        xmlns:rdf="http://www.w3.org/1999/02/22-rdf-syntax-ns#">
  <name>
    <primaryForm>
      <fullText>Marie Heaton</fullText>
    </primaryForm>
  </name>
  <source rdf:resource="isbn:9780806317816">
    <!-- reference a description of the source for this person via relative URI-->
    <description rdf:resource="12345"/>
  </source>
</person>

--Boundary_2_404343994_1311786181077--
```
