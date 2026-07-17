(ns association.facts
  "Industry rule/history catalog for VNO-NCW (Verbond van
  Nederlandse Ondernemingen - Nederlands Christelijk
  Werkgeversverbond, Confederation of Netherlands Industry and
  Employers) -- a 55th industry-association-level source (see
  cloud-itonami-assoc-9411-sau-fsc, -9411-aut-wko, -9411-irl-ibec,
  -9411-nzl-businessnz, -9411-cze-spcr, -9411-ind-cii, -9411-zaf-busa,
  -9411-bra-cni, -9411-ken-kam, -9411-can-chamber, -9411-mex-coparmex,
  -9411-ita-confindustria for the first twelve) per ADR-2607141700
  (cloud-itonami-compliance-fact-federation). The THIRTEENTH entry
  aligned to ISIC 9411 (activities of business, employers, and
  professional membership organizations). Fills the Netherlands'
  previously-open association-axis gap (one of the 15-country gap
  list recorded at tick 147) -- the Netherlands now has real,
  individually verified facts across ALL THREE axes (country:
  cloud-itonami-iso3166-nld statute.facts; municipality:
  cloud-itonami-municipality-nld-amsterdam; association: this
  entry).

  Both entries directly WebFetch-verified against vno-ncw.nl's own
  official 'Historie' page (https://www.vno-ncw.nl/historie), which
  renders successfully and states verbatim: 'Wat nu VNO-NCW is, begon
  in 1899 met de oprichting van de Vereeniging van Nederlandse
  Werkgevers (VNW)' (what is now VNO-NCW began in 1899 with the
  founding of the Vereeniging van Nederlandse Werkgevers) and 'In
  1997 besloten VNO en NCW om te fuseren tot wat nu VNO-NCW is' (in
  1997 VNO and NCW decided to merge into what is now VNO-NCW).

  NOTE ON A GENUINE SOURCE CONFLICT: en.wikipedia.org's own article
  and Wikidata (Q2054190) both state VNO-NCW was 'founded in 1996',
  contradicting vno-ncw.nl's own official page, which explicitly says
  the 1997 merger decision. Per this session's established discipline
  of preferring a directly-read primary source over WebSearch/
  secondary-source synthesis when they conflict, the 1997 date from
  vno-ncw.nl's own official page is used here, and this discrepancy
  is documented transparently rather than silently picking one or
  averaging. Founders' names (e.g. Derk Willem Stork, Jacques van der
  Marken) incidentally encountered on the official page are NOT
  persisted here per this project's no-personal-names rule.

  An association not in `catalog` has NO spec-basis, full stop; never
  fabricate one.")

(def catalog
  "association-slug -> vector of association-rule entries."
  {"vnoncw"
   [{:association-rule/id "vnoncw.predecessor-vnw-1899"
     :association-rule/title "Vereeniging van Nederlandse Werkgevers (VNW), VNO-NCW's earliest predecessor, founded 1899 (vno-ncw.nl official 'Historie' page)"
     :association-rule/association "vnoncw"
     :association-rule/isic "9411"
     :association-rule/country "NLD"
     :association-rule/kind :governance-program
     :association-rule/url "https://www.vno-ncw.nl/historie"
     :association-rule/url-provenance :official-vno-ncw-nl
     :association-rule/established-date "1899"
     :association-rule/retrieved-at "2026-07-17"
     :association-rule/topic #{:governance}}
    {:association-rule/id "vnoncw.merger-1997"
     :association-rule/title "VNO and NCW decided to merge into VNO-NCW in 1997 (vno-ncw.nl official 'Historie' page; NOTE: this conflicts with en.wikipedia.org and Wikidata Q2054190, which both state 1996 -- the official primary source's own date (1997) is used here per this session's source-conflict discipline)"
     :association-rule/association "vnoncw"
     :association-rule/isic "9411"
     :association-rule/country "NLD"
     :association-rule/kind :governance-program
     :association-rule/url "https://www.vno-ncw.nl/historie"
     :association-rule/url-provenance :official-vno-ncw-nl
     :association-rule/established-date "1997"
     :association-rule/retrieved-at "2026-07-17"
     :association-rule/topic #{:governance}}]})

(defn spec-basis [association] (get catalog association))

(defn coverage
  ([] (coverage (keys catalog)))
  ([associations]
   (let [have (filter catalog associations)
         missing (remove catalog associations)]
     {:requested (count associations)
      :covered (count have)
      :covered-associations (vec (sort have))
      :missing-associations (vec (sort missing))
      :note (str "cloud-itonami-assoc-9411-nld-vnoncw Wave 0 (ADR-2607141700): "
                 (count (get catalog "vnoncw")) " VNO-NCW entries seeded "
                 "with vno-ncw.nl official Historie page (NOTE: its 1997 merger date "
                 "conflicts with Wikipedia/Wikidata's 1996 -- the primary source's own "
                 "date is used, transparently flagged rather than silently reconciled). "
                 "Extend `association.facts/catalog`, never fabricate an id/url.")})))

(defn by-topic [association topic]
  (filterv #(contains? (:association-rule/topic %) topic) (spec-basis association)))
