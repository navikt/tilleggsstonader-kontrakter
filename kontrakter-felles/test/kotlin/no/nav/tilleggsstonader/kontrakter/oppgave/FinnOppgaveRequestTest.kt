package no.nav.tilleggsstonader.kontrakter.oppgave

import no.nav.tilleggsstonader.kontrakter.felles.Behandlingstema
import no.nav.tilleggsstonader.kontrakter.felles.Enhet
import no.nav.tilleggsstonader.kontrakter.felles.JsonMapperProvider.jsonMapper
import no.nav.tilleggsstonader.kontrakter.felles.Stønadstype
import no.nav.tilleggsstonader.kontrakter.felles.Tema
import no.nav.tilleggsstonader.kontrakter.felles.behandlendeEnhet
import no.nav.tilleggsstonader.kontrakter.felles.tilBehandlingstema
import no.nav.tilleggsstonader.kontrakter.felles.tilTema
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import tools.jackson.module.kotlin.readValue

class FinnOppgaveRequestTest {
    @Test
    fun `reise for å komme i arbeid rutes til tiltaksenheten med eget behandlingstema`() {
        val stønadstype = Stønadstype.REISE_ARBEID
        val behandlingstema = stønadstype.tilBehandlingstema()

        assertThat(stønadstype.tilTema()).isEqualTo(Tema.TSR)
        assertThat(stønadstype.behandlendeEnhet()).isEqualTo(Enhet.NAV_TILTAK_OSLO)
        assertThat(jsonMapper.writeValueAsString(behandlingstema)).isEqualTo("\"ab0297\"")
        assertThat(jsonMapper.readValue<Behandlingstema>("\"ab0297\"")).isEqualTo(behandlingstema)
    }

    @Test
    fun `Kan konvertere fra json til FinnOppgaveRequest`() {
        val finnOppgaveRequestString =
            """
            {
              "tema": ["TSO","TSR"],
              "behandlingstema": "ab0300",
              "behandlingstype": "NASJONAL",
              "erUtenMappe": false,
              "oppgavetype": "BehandleSak",
              "enhet": "1234",
              "saksbehandler": "John Smith",
              "aktørId": "12345678",
              "journalpostId": "J123456",
              "saksreferanse": "S123456",
              "tilordnetRessurs": "Jane Smith",
              "tildeltRessurs": true,
              "opprettetFomTidspunkt": "2023-01-12T08:21:16.290013",
              "opprettetTomTidspunkt": "2023-01-12T08:21:16.290013",
              "fristFomDato": "2000-10-31",
              "fristTomDato": "2000-10-31",
              "aktivFomDato": "2000-10-31",
              "aktivTomDato": "2000-10-31",
              "mappeId": 12345,
              "limit" : 10,
              "offset" : 0,
              "sorteringsrekkefolge" : "ASC",
              "sorteringsfelt" : "FRIST"
            }
            """.trimIndent()

        val request = jsonMapper.readValue<FinnOppgaveRequest>(finnOppgaveRequestString)
        val requestJson = jsonMapper.writerWithDefaultPrettyPrinter().writeValueAsString(request)

        assertThat(requestJson).isEqualToIgnoringWhitespace(finnOppgaveRequestString)
    }

    @Test
    fun `Kan konvertere fra json til FinnOppgaveRequest med ett tema`() {
        val finnOppgaveRequestString =
            """
            {
              "tema": "TSO",
              "behandlingstema": "ab0300",
              "behandlingstype": "NASJONAL",
              "erUtenMappe": false,
              "oppgavetype": "BehandleSak",
              "enhet": "1234",
              "saksbehandler": "John Smith",
              "aktørId": "12345678",
              "journalpostId": "J123456",
              "saksreferanse": "S123456",
              "tilordnetRessurs": "Jane Smith",
              "tildeltRessurs": true,
              "opprettetFomTidspunkt": "2023-01-12T08:21:16.290013",
              "opprettetTomTidspunkt": "2023-01-12T08:21:16.290013",
              "fristFomDato": "2000-10-31",
              "fristTomDato": "2000-10-31",
              "aktivFomDato": "2000-10-31",
              "aktivTomDato": "2000-10-31",
              "mappeId": 12345,
              "limit" : 10,
              "offset" : 0,
              "sorteringsrekkefolge" : "ASC",
              "sorteringsfelt" : "FRIST"
            }
            """.trimIndent()
        val finnOppgaveRequestForventetString =
            """
            {
              "tema": ["TSO"],
              "behandlingstema": "ab0300",
              "behandlingstype": "NASJONAL",
              "erUtenMappe": false,
              "oppgavetype": "BehandleSak",
              "enhet": "1234",
              "saksbehandler": "John Smith",
              "aktørId": "12345678",
              "journalpostId": "J123456",
              "saksreferanse": "S123456",
              "tilordnetRessurs": "Jane Smith",
              "tildeltRessurs": true,
              "opprettetFomTidspunkt": "2023-01-12T08:21:16.290013",
              "opprettetTomTidspunkt": "2023-01-12T08:21:16.290013",
              "fristFomDato": "2000-10-31",
              "fristTomDato": "2000-10-31",
              "aktivFomDato": "2000-10-31",
              "aktivTomDato": "2000-10-31",
              "mappeId": 12345,
              "limit" : 10,
              "offset" : 0,
              "sorteringsrekkefolge" : "ASC",
              "sorteringsfelt" : "FRIST"
            }
            """.trimIndent()

        val request = jsonMapper.readValue<FinnOppgaveRequest>(finnOppgaveRequestString)
        val requestJson = jsonMapper.writerWithDefaultPrettyPrinter().writeValueAsString(request)

        assertThat(requestJson).isEqualToIgnoringWhitespace(finnOppgaveRequestForventetString)
    }
}
