This document is a placeholder for the definition of the GEDCOM X-defined mechanism for applying RDF properties 
to a web resource via HTTP headers.

Current thinking is around three options:

### Option 1: Explicit Header Names ###

We could come up a big table of header names that map to known RDF properties. The implicit subject of
statement would be the resource supplied in the HTTP body.

```
HTTP/1.1 200 OK
X-DCTERMS-creator: Elizabeth Shown Mills
X-DCTERMS-title: Evidence Explained
X-DCTERMS-bibliographicCitation: ...
```

### Option 2: Generic Header With Implicit Subject ###

We could come up with a few header names for making generic RDF statements and define their
syntax and meaning. Again, the implicit subject of statement would be the resource supplied in 
the HTTP body.

```
HTTP/1.1 200 OK
X-RDF: <http://purl.org/dc/terms/creator> "Elizabeth Shown Mills"
X-RDF: <http://purl.org/dc/terms/title> "Evidence Explained"
X-RDF: <http://purl.org/dc/terms/bibliographicCitation> "..."
```

### Option 3: Generic Header With Explicit Subject ###

We could define a single HTTP header that has as its value a full RDF statement including an
explicit subject (note the reference to the current resource denoted by "#" in the example 
below).

```
HTTP/1.1 200 OK
X-RDF: <#> <http://purl.org/dc/terms/creator> "Elizabeth Shown Mills"
X-RDF: <#> <http://purl.org/dc/terms/title> "Evidence Explained"
X-RDF: <#> <http://purl.org/dc/terms/bibliographicCitation> "Evidence Explained"
```
