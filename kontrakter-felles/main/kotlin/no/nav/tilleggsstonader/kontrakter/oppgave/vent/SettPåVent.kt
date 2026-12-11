package no.nav.tilleggsstonader.kontrakter.oppgave.vent

import java.time.LocalDate

/**
 * Requester og response mot tilleggsstonader-integrasjoner
 */
data class SettPåVentRequest(
    val oppgaveId: Long,
    val kommentar: String?,
    val frist: LocalDate,
    val beholdOppgave: Boolean,
    val endretAvEnhetsnr: String?,
)

data class OppdaterPåVentRequest(
    val oppgaveId: Long,
    val oppgaveVersjon: Int,
    val kommentar: String?,
    val frist: LocalDate,
    val beholdOppgave: Boolean,
    val endretAvEnhetsnr: String?,
)

data class SettPåVentResponse(
    val oppgaveId: Long,
    val oppgaveVersjon: Int,
)

data class TaAvVentRequest(
    val oppgaveId: Long,
    val kommentar: String?,
    val beholdOppgave: Boolean,
    val frist: LocalDate,
    val endretAvEnhetsnr: String?,
)

data class TaAvVentSystemRequest(
    val oppgaveId: Long,
    val kommentar: String?,
    val frist: LocalDate,
)
