# cloud-itonami-assoc-9411-nld-vnoncw

Industry rule/history catalog for **VNO-NCW** (Confederation of
Netherlands Industry and Employers) — the THIRTEENTH entry aligned to
**ISIC 9411** (activities of business, employers, and professional
membership organizations), alongside
[`-9411-sau-fsc`](https://github.com/cloud-itonami/cloud-itonami-assoc-9411-sau-fsc)
(Saudi Arabia),
[`-9411-aut-wko`](https://github.com/cloud-itonami/cloud-itonami-assoc-9411-aut-wko)
(Austria),
[`-9411-irl-ibec`](https://github.com/cloud-itonami/cloud-itonami-assoc-9411-irl-ibec)
(Ireland),
[`-9411-nzl-businessnz`](https://github.com/cloud-itonami/cloud-itonami-assoc-9411-nzl-businessnz)
(New Zealand),
[`-9411-cze-spcr`](https://github.com/cloud-itonami/cloud-itonami-assoc-9411-cze-spcr)
(Czech Republic),
[`-9411-ind-cii`](https://github.com/cloud-itonami/cloud-itonami-assoc-9411-ind-cii)
(India),
[`-9411-zaf-busa`](https://github.com/cloud-itonami/cloud-itonami-assoc-9411-zaf-busa)
(South Africa),
[`-9411-bra-cni`](https://github.com/cloud-itonami/cloud-itonami-assoc-9411-bra-cni)
(Brazil),
[`-9411-ken-kam`](https://github.com/cloud-itonami/cloud-itonami-assoc-9411-ken-kam)
(Kenya),
[`-9411-can-chamber`](https://github.com/cloud-itonami/cloud-itonami-assoc-9411-can-chamber)
(Canada),
[`-9411-mex-coparmex`](https://github.com/cloud-itonami/cloud-itonami-assoc-9411-mex-coparmex)
(Mexico), and
[`-9411-ita-confindustria`](https://github.com/cloud-itonami/cloud-itonami-assoc-9411-ita-confindustria)
(Italy). Part of the
[`cloud-itonami`](https://github.com/cloud-itonami) compliance-fact
family (ADR-2607141700, `cloud-itonami-compliance-fact-federation`,
in `com-junkawasaki/root`).

## Sourcing note

This repo fills the Netherlands' previously-open association-axis gap
(one of the 15-country gap list recorded at tick 147). The
Netherlands now has real, individually verified facts across all
three axes: country
([`cloud-itonami-iso3166-nld`](https://github.com/cloud-itonami/cloud-itonami-iso3166-nld)),
municipality
([`cloud-itonami-municipality-nld-amsterdam`](https://github.com/cloud-itonami/cloud-itonami-municipality-nld-amsterdam)),
and association (this repo).

**A genuine source conflict was found and documented transparently**:
`vno-ncw.nl`'s own official "Historie" page states the VNO/NCW merger
decision was in **1997**, while `en.wikipedia.org` and Wikidata
(Q2054190) both state VNO-NCW was "founded in **1996**". Per this
session's established discipline of preferring a directly-read
primary source over WebSearch/secondary-source synthesis when they
conflict, this repo uses the official page's own 1997 date, and flags
the discrepancy explicitly rather than silently picking one.

## Scope

A **read-only reference/archive** catalog — not an Advisor⊣Governor
actuation actor. It proposes or executes nothing on VNO-NCW's behalf.

Coverage is reported honestly (see `association.facts/coverage`): an
association not in `catalog` has **no spec-basis**, full stop — never
fabricate one.

## Data

- `src/association/facts.cljc` — the catalog, source of truth.
- `schema/association-rule.edn` — DataScript schema.
- `data/datascript-tx.edn` — derived DataScript tx-data (query this
  alongside other `cloud-itonami`/`etzhayyim` compliance-fact sources via
  `com-junkawasaki/root`'s `scripts/compliance-fact-query.cljs`).

Both entries directly WebFetch-verified against `vno-ncw.nl`'s own
Historie page: the 1899 founding of the Vereeniging van Nederlandse
Werkgevers (VNW, VNO-NCW's earliest predecessor), and the 1997
decision by VNO and NCW to merge into VNO-NCW.

## License

AGPL-3.0-or-later (matches the `cloud-itonami-iso3166-*` /
`-municipality-*` / `-assoc-*` / `-lei-*` convention). Policy text
itself remains VNO-NCW's; this repo stores only citation metadata
(id/title/url/dates), not full text.
