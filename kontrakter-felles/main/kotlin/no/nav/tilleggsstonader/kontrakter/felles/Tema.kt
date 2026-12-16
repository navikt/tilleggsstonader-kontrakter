package no.nav.tilleggsstonader.kontrakter.felles

/**
 * Brukes i Nav for å klassifisere dokumenter og oppgaver etter fagområde eller forretningsfunksjon på tvers av fagområder
 */
enum class Tema {
    TSO,
    TSR,
    ;

    companion object {
        fun gjelderTemaTilleggsstønader(tema: String?) =
            TSO.name.equals(tema, ignoreCase = true) ||
                TSR.name.equals(tema, ignoreCase = true)
    }
}

fun Stønadstype.tilTema(): Tema =
    when (this) {
        Stønadstype.BARNETILSYN -> Tema.TSO
        Stønadstype.LÆREMIDLER -> Tema.TSO
        Stønadstype.BOUTGIFTER -> Tema.TSO
        Stønadstype.DAGLIG_REISE_TSO -> Tema.TSO
        Stønadstype.DAGLIG_REISE_TSR -> Tema.TSR
        Stønadstype.REISE_TIL_SAMLING_TSO -> Tema.TSO
        Stønadstype.REISE_TIL_SAMLING_TSR -> Tema.TSR
        Stønadstype.FLYTTING_TSO -> Tema.TSO
        Stønadstype.FLYTTING_TSR -> Tema.TSR
        Stønadstype.REISE_OPPSTART_AVSLUTNING_HJEMREISE_TSO -> Tema.TSO
        Stønadstype.REISE_OPPSTART_AVSLUTNING_HJEMREISE_TSR -> Tema.TSR
        Stønadstype.REISE_ARBEID -> Tema.TSR
    }
