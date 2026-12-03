package no.nav.tilleggsstonader.kontrakter.søknad.reisetilsamling

import no.nav.tilleggsstonader.kontrakter.felles.Språkkode
import no.nav.tilleggsstonader.kontrakter.søknad.Avsnitt
import no.nav.tilleggsstonader.kontrakter.søknad.DatoFelt
import no.nav.tilleggsstonader.kontrakter.søknad.EnumFelt
import no.nav.tilleggsstonader.kontrakter.søknad.EnumFlereValgFelt
import no.nav.tilleggsstonader.kontrakter.søknad.JaNei
import no.nav.tilleggsstonader.kontrakter.søknad.SelectFelt
import no.nav.tilleggsstonader.kontrakter.søknad.VerdiFelt
import no.nav.tilleggsstonader.kontrakter.søknad.felles.AktivitetAvsnitt
import no.nav.tilleggsstonader.kontrakter.søknad.felles.AnnenAktivitetType
import no.nav.tilleggsstonader.kontrakter.søknad.felles.ReisemåteAvsnitt

data class TilleggsopplysningerAnnenAktivitetAvsnitt(
    val erLærlingEllerLiknende: EnumFelt<JaNei>?,
    val fårDekketReise: EnumFelt<JaNei>?,
    val erUnder25År: EnumFelt<JaNei>?,
    val måBetaleForReiseTilSkole: EnumFelt<JaNei>?,
) : Avsnitt {
    override fun språkMapper(): Map<Språkkode, String> =
        mapOf(
            Språkkode.NB to "Tilleggssopplysninger om annen aktivitet",
        )
}

enum class AktivitetTypeUtdanning {
    VIDEREGÅENDE,
    OPPLÆRING_FOR_VOKSNE,
    ANNET_TILTAK,
}

data class ReiseTilSamlingAktivitetAvsnitt(
    override val aktiviteter: EnumFlereValgFelt<String>?,
    override val annenAktivitet: EnumFelt<AnnenAktivitetType>?,
    override val lønnetAktivitet: EnumFelt<JaNei>?,
    val tilleggsopplysningerAnnenAktivitet: TilleggsopplysningerAnnenAktivitetAvsnitt?,
    val annenAktivitetTypeUtdanning: EnumFelt<AktivitetTypeUtdanning>?,
) : AktivitetAvsnitt

data class Samling(
    val fom: DatoFelt?,
    val tom: DatoFelt?,
    val erObligatorisk: EnumFelt<JaNei>?,
    val adresse: Adresse?,
    val antallKilometerEnVei: VerdiFelt<String>?,
    val reisemåte: ReisemåteAvsnitt? = null,
)

data class Adresse(
    val land: SelectFelt<String>?,
    val gateadresse: VerdiFelt<String>?,
    val postnummer: VerdiFelt<String>?,
    val poststed: VerdiFelt<String>?,
)

data class AvreiseadresseAvsnitt(
    val skalReiseFraFolkeregistrertAdresse: EnumFelt<JaNei>?,
    val adresseDetSkalReisesFra: Adresse?,
) : Avsnitt {
    override fun språkMapper(): Map<Språkkode, String> =
        mapOf(
            Språkkode.NB to "Avreiseadresse",
        )
}
