package no.nav.tilleggsstonader.kontrakter.dokarkiv

import no.nav.tilleggsstonader.kontrakter.felles.Stønadstype

enum class Dokumenttype {
    BARNETILSYN_SØKNAD,
    BARNETILSYN_SØKNAD_VEDLEGG,
    BARNETILSYN_VEDTAKSBREV,
    BARNETILSYN_FRITTSTÅENDE_BREV,
    BARNETILSYN_INTERNT_VEDTAK,
    BARNETILSYN_KLAGE_VEDTAKSBREV,
    BARNETILSYN_KLAGE_INTERNT_VEDTAK,

    LÆREMIDLER_SØKNAD,
    LÆREMIDLER_SØKNAD_VEDLEGG,
    LÆREMIDLER_VEDTAKSBREV,
    LÆREMIDLER_FRITTSTÅENDE_BREV,
    LÆREMIDLER_INTERNT_VEDTAK,
    LÆREMIDLER_KLAGE_VEDTAKSBREV,
    LÆREMIDLER_KLAGE_INTERNT_VEDTAK,

    // BOUTGIFTER_SØKNAD, // foreløoig ingen
    // BOUTGIFTER_SØKNAD_VEDLEGG,
    BOUTGIFTER_VEDTAKSBREV,
    BOUTGIFTER_FRITTSTÅENDE_BREV,
    BOUTGIFTER_INTERNT_VEDTAK,
    BOUTGIFTER_KLAGE_VEDTAKSBREV,
    BOUTGIFTER_KLAGE_INTERNT_VEDTAK,

    // DAGLIG_REISE_TSO_SØKNAD,
    // DAGLIG_REISE_TSO_SØKNAD_VEDLEGG,
    DAGLIG_REISE_TSO_VEDTAKSBREV,
    DAGLIG_REISE_TSO_FRITTSTÅENDE_BREV,
    DAGLIG_REISE_TSO_INTERNT_VEDTAK,
    DAGLIG_REISE_TSO_KLAGE_VEDTAKSBREV,
    DAGLIG_REISE_TSO_KLAGE_INTERNT_VEDTAK,
    DAGLIG_REISE_TSO_KJØRELISTE,
    DAGLIG_REISE_TSO_KJØRELISTE_VEDLEGG,

    // DAGLIG_REISE_TSR_SØKNAD,
    // DAGLIG_REISE_TSR_SØKNAD_VEDLEGG,
    DAGLIG_REISE_TSR_VEDTAKSBREV,
    DAGLIG_REISE_TSR_FRITTSTÅENDE_BREV,
    DAGLIG_REISE_TSR_INTERNT_VEDTAK,
    DAGLIG_REISE_TSR_KLAGE_VEDTAKSBREV,
    DAGLIG_REISE_TSR_KLAGE_INTERNT_VEDTAK,
    DAGLIG_REISE_TSR_KJØRELISTE,
    DAGLIG_REISE_TSR_KJØRELISTE_VEDLEGG,

    REISE_TIL_SAMLING_TSO_SØKNAD,
    REISE_TIL_SAMLING_TSO_SØKNAD_VEDLEGG,
    REISE_TIL_SAMLING_TSO_VEDTAKSBREV,
    REISE_TIL_SAMLING_TSO_FRITTSTÅENDE_BREV,
    REISE_TIL_SAMLING_TSO_INTERNT_VEDTAK,
    REISE_TIL_SAMLING_TSO_KLAGE_VEDTAKSBREV,
    REISE_TIL_SAMLING_TSO_KLAGE_INTERNT_VEDTAK,

    REISE_TIL_SAMLING_TSR_SØKNAD,
    REISE_TIL_SAMLING_TSR_SØKNAD_VEDLEGG,
    REISE_TIL_SAMLING_TSR_VEDTAKSBREV,
    REISE_TIL_SAMLING_TSR_FRITTSTÅENDE_BREV,
    REISE_TIL_SAMLING_TSR_INTERNT_VEDTAK,
    REISE_TIL_SAMLING_TSR_KLAGE_VEDTAKSBREV,
    REISE_TIL_SAMLING_TSR_KLAGE_INTERNT_VEDTAK,

    FLYTTING_TSO_SØKNAD,
    FLYTTING_TSO_SØKNAD_VEDLEGG,
    FLYTTING_TSO_VEDTAKSBREV,
    FLYTTING_TSO_FRITTSTÅENDE_BREV,
    FLYTTING_TSO_INTERNT_VEDTAK,
    FLYTTING_TSO_KLAGE_VEDTAKSBREV,
    FLYTTING_TSO_KLAGE_INTERNT_VEDTAK,

    FLYTTING_TSR_SØKNAD,
    FLYTTING_TSR_SØKNAD_VEDLEGG,
    FLYTTING_TSR_VEDTAKSBREV,
    FLYTTING_TSR_FRITTSTÅENDE_BREV,
    FLYTTING_TSR_INTERNT_VEDTAK,
    FLYTTING_TSR_KLAGE_VEDTAKSBREV,
    FLYTTING_TSR_KLAGE_INTERNT_VEDTAK,

    REISE_OPPSTART_AVSLUTNING_HJEMREISE_TSO_SØKNAD,
    REISE_OPPSTART_AVSLUTNING_HJEMREISE_TSO_SØKNAD_VEDLEGG,
    REISE_OPPSTART_AVSLUTNING_HJEMREISE_TSO_VEDTAKSBREV,
    REISE_OPPSTART_AVSLUTNING_HJEMREISE_TSO_FRITTSTÅENDE_BREV,
    REISE_OPPSTART_AVSLUTNING_HJEMREISE_TSO_INTERNT_VEDTAK,
    REISE_OPPSTART_AVSLUTNING_HJEMREISE_TSO_KLAGE_VEDTAKSBREV,
    REISE_OPPSTART_AVSLUTNING_HJEMREISE_TSO_KLAGE_INTERNT_VEDTAK,

    REISE_OPPSTART_AVSLUTNING_HJEMREISE_TSR_SØKNAD,
    REISE_OPPSTART_AVSLUTNING_HJEMREISE_TSR_SØKNAD_VEDLEGG,
    REISE_OPPSTART_AVSLUTNING_HJEMREISE_TSR_VEDTAKSBREV,
    REISE_OPPSTART_AVSLUTNING_HJEMREISE_TSR_FRITTSTÅENDE_BREV,
    REISE_OPPSTART_AVSLUTNING_HJEMREISE_TSR_INTERNT_VEDTAK,
    REISE_OPPSTART_AVSLUTNING_HJEMREISE_TSR_KLAGE_VEDTAKSBREV,
    REISE_OPPSTART_AVSLUTNING_HJEMREISE_TSR_KLAGE_INTERNT_VEDTAK,

    REISE_ARBEID_SØKNAD,
    REISE_ARBEID_SØKNAD_VEDLEGG,
    REISE_ARBEID_VEDTAKSBREV,
    REISE_ARBEID_FRITTSTÅENDE_BREV,
    REISE_ARBEID_INTERNT_VEDTAK,
    REISE_ARBEID_KLAGE_VEDTAKSBREV,
    REISE_ARBEID_KLAGE_INTERNT_VEDTAK,
}

data class Dokumentyper(
    val søknad: Dokumenttype?,
    val søknadVedlegg: Dokumenttype?,
    val vedtaksbrev: Dokumenttype,
    val frittståendeBrev: Dokumenttype,
    val interntVedtak: Dokumenttype,
    val klageVedtaksbrev: Dokumenttype,
    val klageInterntVedtak: Dokumenttype,
    val kjøreliste: Dokumenttype?,
    val kjørelisteVedlegg: Dokumenttype?,
)

val Stønadstype.dokumenttyper: Dokumentyper
    get() =
        when (this) {
            Stønadstype.BARNETILSYN ->
                Dokumentyper(
                    søknad = Dokumenttype.BARNETILSYN_SØKNAD,
                    søknadVedlegg = Dokumenttype.BARNETILSYN_SØKNAD_VEDLEGG,
                    vedtaksbrev = Dokumenttype.BARNETILSYN_VEDTAKSBREV,
                    frittståendeBrev = Dokumenttype.BARNETILSYN_FRITTSTÅENDE_BREV,
                    interntVedtak = Dokumenttype.BARNETILSYN_INTERNT_VEDTAK,
                    klageVedtaksbrev = Dokumenttype.BARNETILSYN_KLAGE_VEDTAKSBREV,
                    klageInterntVedtak = Dokumenttype.BARNETILSYN_KLAGE_INTERNT_VEDTAK,
                    kjøreliste = null,
                    kjørelisteVedlegg = null,
                )
            Stønadstype.LÆREMIDLER ->
                Dokumentyper(
                    søknad = Dokumenttype.LÆREMIDLER_SØKNAD,
                    søknadVedlegg = Dokumenttype.LÆREMIDLER_SØKNAD_VEDLEGG,
                    vedtaksbrev = Dokumenttype.LÆREMIDLER_VEDTAKSBREV,
                    frittståendeBrev = Dokumenttype.LÆREMIDLER_FRITTSTÅENDE_BREV,
                    interntVedtak = Dokumenttype.LÆREMIDLER_INTERNT_VEDTAK,
                    klageVedtaksbrev = Dokumenttype.LÆREMIDLER_KLAGE_VEDTAKSBREV,
                    klageInterntVedtak = Dokumenttype.LÆREMIDLER_KLAGE_INTERNT_VEDTAK,
                    kjøreliste = null,
                    kjørelisteVedlegg = null,
                )
            Stønadstype.BOUTGIFTER ->
                Dokumentyper(
                    søknad = null,
                    søknadVedlegg = null,
                    vedtaksbrev = Dokumenttype.BOUTGIFTER_VEDTAKSBREV,
                    frittståendeBrev = Dokumenttype.BOUTGIFTER_FRITTSTÅENDE_BREV,
                    interntVedtak = Dokumenttype.BOUTGIFTER_INTERNT_VEDTAK,
                    klageVedtaksbrev = Dokumenttype.BOUTGIFTER_KLAGE_VEDTAKSBREV,
                    klageInterntVedtak = Dokumenttype.BOUTGIFTER_KLAGE_INTERNT_VEDTAK,
                    kjøreliste = null,
                    kjørelisteVedlegg = null,
                )
            Stønadstype.DAGLIG_REISE_TSO ->
                Dokumentyper(
                    søknad = null,
                    søknadVedlegg = null,
                    vedtaksbrev = Dokumenttype.DAGLIG_REISE_TSO_VEDTAKSBREV,
                    frittståendeBrev = Dokumenttype.DAGLIG_REISE_TSO_FRITTSTÅENDE_BREV,
                    interntVedtak = Dokumenttype.DAGLIG_REISE_TSO_INTERNT_VEDTAK,
                    klageVedtaksbrev = Dokumenttype.DAGLIG_REISE_TSO_KLAGE_VEDTAKSBREV,
                    klageInterntVedtak = Dokumenttype.DAGLIG_REISE_TSO_KLAGE_INTERNT_VEDTAK,
                    kjøreliste = Dokumenttype.DAGLIG_REISE_TSO_KJØRELISTE,
                    kjørelisteVedlegg = Dokumenttype.DAGLIG_REISE_TSO_KJØRELISTE_VEDLEGG,
                )
            Stønadstype.DAGLIG_REISE_TSR ->
                Dokumentyper(
                    søknad = null,
                    søknadVedlegg = null,
                    vedtaksbrev = Dokumenttype.DAGLIG_REISE_TSR_VEDTAKSBREV,
                    frittståendeBrev = Dokumenttype.DAGLIG_REISE_TSR_FRITTSTÅENDE_BREV,
                    interntVedtak = Dokumenttype.DAGLIG_REISE_TSR_INTERNT_VEDTAK,
                    klageVedtaksbrev = Dokumenttype.DAGLIG_REISE_TSR_KLAGE_VEDTAKSBREV,
                    klageInterntVedtak = Dokumenttype.DAGLIG_REISE_TSR_KLAGE_INTERNT_VEDTAK,
                    kjøreliste = Dokumenttype.DAGLIG_REISE_TSR_KJØRELISTE,
                    kjørelisteVedlegg = Dokumenttype.DAGLIG_REISE_TSR_KJØRELISTE_VEDLEGG,
                )
            Stønadstype.REISE_TIL_SAMLING_TSO ->
                Dokumentyper(
                    søknad = Dokumenttype.REISE_TIL_SAMLING_TSO_SØKNAD,
                    søknadVedlegg = Dokumenttype.REISE_TIL_SAMLING_TSO_SØKNAD_VEDLEGG,
                    vedtaksbrev = Dokumenttype.REISE_TIL_SAMLING_TSO_VEDTAKSBREV,
                    frittståendeBrev = Dokumenttype.REISE_TIL_SAMLING_TSO_FRITTSTÅENDE_BREV,
                    interntVedtak = Dokumenttype.REISE_TIL_SAMLING_TSO_INTERNT_VEDTAK,
                    klageVedtaksbrev = Dokumenttype.REISE_TIL_SAMLING_TSO_KLAGE_VEDTAKSBREV,
                    klageInterntVedtak = Dokumenttype.REISE_TIL_SAMLING_TSO_KLAGE_INTERNT_VEDTAK,
                    kjøreliste = null,
                    kjørelisteVedlegg = null,
                )
            Stønadstype.REISE_TIL_SAMLING_TSR ->
                Dokumentyper(
                    søknad = Dokumenttype.REISE_TIL_SAMLING_TSR_SØKNAD,
                    søknadVedlegg = Dokumenttype.REISE_TIL_SAMLING_TSR_SØKNAD_VEDLEGG,
                    vedtaksbrev = Dokumenttype.REISE_TIL_SAMLING_TSR_VEDTAKSBREV,
                    frittståendeBrev = Dokumenttype.REISE_TIL_SAMLING_TSR_FRITTSTÅENDE_BREV,
                    interntVedtak = Dokumenttype.REISE_TIL_SAMLING_TSR_INTERNT_VEDTAK,
                    klageVedtaksbrev = Dokumenttype.REISE_TIL_SAMLING_TSR_KLAGE_VEDTAKSBREV,
                    klageInterntVedtak = Dokumenttype.REISE_TIL_SAMLING_TSR_KLAGE_INTERNT_VEDTAK,
                    kjøreliste = null,
                    kjørelisteVedlegg = null,
                )
            Stønadstype.FLYTTING_TSO ->
                Dokumentyper(
                    søknad = Dokumenttype.FLYTTING_TSO_SØKNAD,
                    søknadVedlegg = Dokumenttype.FLYTTING_TSO_SØKNAD_VEDLEGG,
                    vedtaksbrev = Dokumenttype.FLYTTING_TSO_VEDTAKSBREV,
                    frittståendeBrev = Dokumenttype.FLYTTING_TSO_FRITTSTÅENDE_BREV,
                    interntVedtak = Dokumenttype.FLYTTING_TSO_INTERNT_VEDTAK,
                    klageVedtaksbrev = Dokumenttype.FLYTTING_TSO_KLAGE_VEDTAKSBREV,
                    klageInterntVedtak = Dokumenttype.FLYTTING_TSO_KLAGE_INTERNT_VEDTAK,
                    kjøreliste = null,
                    kjørelisteVedlegg = null,
                )
            Stønadstype.FLYTTING_TSR ->
                Dokumentyper(
                    søknad = Dokumenttype.FLYTTING_TSR_SØKNAD,
                    søknadVedlegg = Dokumenttype.FLYTTING_TSR_SØKNAD_VEDLEGG,
                    vedtaksbrev = Dokumenttype.FLYTTING_TSR_VEDTAKSBREV,
                    frittståendeBrev = Dokumenttype.FLYTTING_TSR_FRITTSTÅENDE_BREV,
                    interntVedtak = Dokumenttype.FLYTTING_TSR_INTERNT_VEDTAK,
                    klageVedtaksbrev = Dokumenttype.FLYTTING_TSR_KLAGE_VEDTAKSBREV,
                    klageInterntVedtak = Dokumenttype.FLYTTING_TSR_KLAGE_INTERNT_VEDTAK,
                    kjøreliste = null,
                    kjørelisteVedlegg = null,
                )
            Stønadstype.REISE_OPPSTART_AVSLUTNING_HJEMREISE_TSO ->
                Dokumentyper(
                    søknad = Dokumenttype.REISE_OPPSTART_AVSLUTNING_HJEMREISE_TSO_SØKNAD,
                    søknadVedlegg = Dokumenttype.REISE_OPPSTART_AVSLUTNING_HJEMREISE_TSO_SØKNAD_VEDLEGG,
                    vedtaksbrev = Dokumenttype.REISE_OPPSTART_AVSLUTNING_HJEMREISE_TSO_VEDTAKSBREV,
                    frittståendeBrev = Dokumenttype.REISE_OPPSTART_AVSLUTNING_HJEMREISE_TSO_FRITTSTÅENDE_BREV,
                    interntVedtak = Dokumenttype.REISE_OPPSTART_AVSLUTNING_HJEMREISE_TSO_INTERNT_VEDTAK,
                    klageVedtaksbrev = Dokumenttype.REISE_OPPSTART_AVSLUTNING_HJEMREISE_TSO_KLAGE_VEDTAKSBREV,
                    klageInterntVedtak = Dokumenttype.REISE_OPPSTART_AVSLUTNING_HJEMREISE_TSO_KLAGE_INTERNT_VEDTAK,
                    kjøreliste = null,
                    kjørelisteVedlegg = null,
                )
            Stønadstype.REISE_OPPSTART_AVSLUTNING_HJEMREISE_TSR ->
                Dokumentyper(
                    søknad = Dokumenttype.REISE_OPPSTART_AVSLUTNING_HJEMREISE_TSR_SØKNAD,
                    søknadVedlegg = Dokumenttype.REISE_OPPSTART_AVSLUTNING_HJEMREISE_TSR_SØKNAD_VEDLEGG,
                    vedtaksbrev = Dokumenttype.REISE_OPPSTART_AVSLUTNING_HJEMREISE_TSR_VEDTAKSBREV,
                    frittståendeBrev = Dokumenttype.REISE_OPPSTART_AVSLUTNING_HJEMREISE_TSR_FRITTSTÅENDE_BREV,
                    interntVedtak = Dokumenttype.REISE_OPPSTART_AVSLUTNING_HJEMREISE_TSR_INTERNT_VEDTAK,
                    klageVedtaksbrev = Dokumenttype.REISE_OPPSTART_AVSLUTNING_HJEMREISE_TSR_KLAGE_VEDTAKSBREV,
                    klageInterntVedtak = Dokumenttype.REISE_OPPSTART_AVSLUTNING_HJEMREISE_TSR_KLAGE_INTERNT_VEDTAK,
                    kjøreliste = null,
                    kjørelisteVedlegg = null,
                )
            Stønadstype.REISE_ARBEID ->
                Dokumentyper(
                    søknad = Dokumenttype.REISE_ARBEID_SØKNAD,
                    søknadVedlegg = Dokumenttype.REISE_ARBEID_SØKNAD_VEDLEGG,
                    vedtaksbrev = Dokumenttype.REISE_ARBEID_VEDTAKSBREV,
                    frittståendeBrev = Dokumenttype.REISE_ARBEID_FRITTSTÅENDE_BREV,
                    interntVedtak = Dokumenttype.REISE_ARBEID_INTERNT_VEDTAK,
                    klageVedtaksbrev = Dokumenttype.REISE_ARBEID_KLAGE_VEDTAKSBREV,
                    klageInterntVedtak = Dokumenttype.REISE_ARBEID_KLAGE_INTERNT_VEDTAK,
                    kjøreliste = null,
                    kjørelisteVedlegg = null,
                )
        }
