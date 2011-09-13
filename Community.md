Quick Links
-----------

* [[Home|http://gedcomx.org/Home]]
* [[Official Repository|https://github.com/FamilySearch/gedcomx]]
* [Blog](http://familysearch.github.com/gedcomx/atom.xml)
* [[Wiki|https://github.com/FamilySearch/gedcomx/wiki]]
* [[Issue Tracker|https://github.com/FamilySearch/gedcomx/issues]]
* [Calendar](http://www.google.com/calendar/embed?src=gedcomx.org_j2q5ncshhtou4fed3mdgrbrpe4%40group.calendar.google.com&ctz=UTC)

Getting Started
---------------

The GEDCOM X project is maintained at [[Github|https://github.com]], allowing us to
leverage the powerful collaboration features that Github provides.

If you haven't worked with Git yet, now's the time to start! (We promise, you'll never go back.) Github
has accumulated a lot of great resources on how to get started at [[github:help|http://help.github.com/]].
Get familiar with the Github [[M.O.|http://en.wiktionary.org/wiki/modus_operandi]], and take particular
note of how to [[fork a repo|http://help.github.com/fork-a-repo]], how to [[send a pull request|http://help.github.com/pull-requests/]],
and how to [[be social|http://help.github.com/be-social/]].

To get started with Git, we'd recommend [[Pro Git|http://progit.org/]].

Connecting With The Community
-----------------------------

Well, the first thing you'll want to do is make sure you're [watching the project](http://help.github.com/be-social/).
You might even be interested in following some of the people involved in the project.

The project has [a blog](http://familysearch.github.com/gedcomx/atom.xml) to which news, announcements, and other articles
are posted. For now, it's just an [ATOM feed](http://en.wikipedia.org/wiki/Atom_%28standard%29) that you can subscribe to.

The project has [a calendar](http://www.google.com/calendar/embed?src=gedcomx.org_j2q5ncshhtou4fed3mdgrbrpe4%40group.calendar.google.com&ctz=UTC)
that is used to schedule meetings and other events, available in
[XML](http://www.google.com/calendar/feeds/gedcomx.org_j2q5ncshhtou4fed3mdgrbrpe4%40group.calendar.google.com/public/basic),
[iCAL](http://www.google.com/calendar/ical/gedcomx.org_j2q5ncshhtou4fed3mdgrbrpe4%40group.calendar.google.com/public/basic.ics),
and [HTML](http://www.google.com/calendar/embed?src=gedcomx.org_j2q5ncshhtou4fed3mdgrbrpe4%40group.calendar.google.com&ctz=UTC) formats.

If you feel like you need to ask a question, we recommend that you put your question in the form of a task and submit a new issue
so we can discuss it. For example, if you've got a question about something regarding source references, create a new issue
entitled "clarify source references regarding ..." and put a statement about what needs to be clarified in the description.
If it's a technical question, try submitting it to [stackoverflow using tag "gedcomx"] (http://stackoverflow.com/questions/tagged/gedcomx)
or tweet at "#gedcomx".

We don't have a mailing list. At least, not yet. We just haven't needed one yet. If you feel like you'd like to take a stab
at convincing us that we need one, leave your comment on [issue #42](https://github.com/FamilySearch/gedcomx/issues/42)

GEDCOM X Development Platform
-----------------------------

The official GEDCOM X repository is established by [[FamilySearch|http://familysearch.org]] at
[[FamilySearch/gedcomx|https://github.com/FamilySearch/gedcomx]]. Issues are managed by the
[[issue tracker|https://github.com/FamilySearch/gedcomx/issues]]. Documentation is managed
[[by the wiki|https://github.com/FamilySearch/gedcomx/wiki]].

Continuous development is generously supported by [[CloudBees|http://cloudbees.com/]] through
their [[open source program|http://www.cloudbees.com/foss/]]. Builds of the
GEDCOM X model, schemas, and site are done by the [[GEDCOM Jenkins instance|https://gedcom.ci.cloudbees.com//]].
The [[gedcomx.org|http://gedcomx.org]] site is powered by an instance of [Google App Engine](https://appengine.google.com/)
paid for by [[FamilySearch|http://familysearch.org]].

The GEDCOM X schemas and interfaces are defined in [[Java|http://en.wikipedia.org/wiki/Java_%28programming_language%29]].
The [[XML|http://en.wikipedia.org/wiki/Xml]] structures are defined using [[JAXB|http://en.wikipedia.org/wiki/JAXB]]. The
[[REST|http://en.wikipedia.org/wiki/Representational_State_Transfer]] interfaces are defined using
[[JAX-RS|http://en.wikipedia.org/wiki/Java_API_for_RESTful_Web_Services]]. The [[JSON|http://en.wikipedia.org/wiki/Json]]
structures are defined using the [[Jackson|http://jackson.codehaus.org/]] library. Documentation of the schemas and
interfaces are pulled from the Java source code using [[Enunciate|http://enunciate.codehaus.org]]. Enunciate also generates
stubs for GEDCOM X client-side libraries (for more information, see [[Code]]).

Contributing Patches, Proposals, and Extensions
-----------------------------------------------

If GEDCOM X is missing something, please consider making it better! Don't be shy about 
[[forking the repo|http://help.github.com/fork-a-repo]] and [[sending a pull request|http://help.github.com/pull-requests]].
Also use the [[issue tracker|https://github.com/FamilySearch/gedcomx/issues]] to open up
and issue and start a conversation. For larger changes (such as a new GEDCOM X model or application profile), you
may need to create a new document on the [[wiki|https://github.com/FamilySearch/gedcomx/wiki]] that defines 
the formal proposal.