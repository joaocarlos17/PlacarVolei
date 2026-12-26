package com.example.placarvolei

import android.app.Activity
import android.app.AlertDialog
import android.os.Bundle
import android.view.View
import android.widget.PopupMenu
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {

    private val nomes = arrayOf("Casa", "Visitantes")
    private val pontos = IntArray(2)   // [casa, visitantes] no set atual
    private val sets = IntArray(2)     // sets vencidos [casa, visitantes]

    private lateinit var placares: Array<TextView>
    private lateinit var setsTxt: Array<TextView>
    private lateinit var status: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        placares = arrayOf(findViewById(R.id.scoreHome), findViewById(R.id.scoreAway))
        setsTxt = arrayOf(findViewById(R.id.setsHome), findViewById(R.id.setsAway))
        status = findViewById(R.id.status)

        val cards = arrayOf<View>(findViewById(R.id.cardHome), findViewById(R.id.cardAway))
        val menus = arrayOf<View>(findViewById(R.id.menuHome), findViewById(R.id.menuAway))

        for (t in 0..1) {
            cards[t].setOnClickListener { marcarPonto(t) }
            menus[t].setOnClickListener { abrirMenu(t, it) }
        }
        findViewById<View>(R.id.btnReset).setOnClickListener { confirmarNovoJogo() }

        atualizarTela()
    }

    private fun partidaEncerrada() = sets[0] >= 3 || sets[1] >= 3

    private fun marcarPonto(t: Int) {
        if (partidaEncerrada()) {
            Toast.makeText(this, "Partida encerrada. Toque em Novo jogo.", Toast.LENGTH_SHORT).show()
            return
        }
        val outro = 1 - t
        pontos[t]++

        // Regra: 25 pontos com diferença de 2 (no 5º set, 15 pontos)
        val meta = if (sets[0] + sets[1] == 4) 15 else 25
        if (pontos[t] >= meta && pontos[t] - pontos[outro] >= 2) {
            sets[t]++
            pontos[0] = 0
            pontos[1] = 0
            val msg = if (partidaEncerrada()) "${nomes[t]} venceu a partida!" else "Set para ${nomes[t]}!"
            Toast.makeText(this, msg, Toast.LENGTH_LONG).show()
        }
        atualizarTela()
    }

    private fun abrirMenu(t: Int, ancora: View) {
        val menu = PopupMenu(this, ancora)
        menu.menu.add(0, 1, 0, "Diminuir 1 ponto")
        menu.menu.add(0, 2, 1, "Diminuir 1 set")
        menu.menu.add(0, 3, 2, "Zerar pontos deste time")
        menu.setOnMenuItemClickListener { item ->
            when (item.itemId) {
                1 -> if (pontos[t] > 0) pontos[t]--
                2 -> if (sets[t] > 0) sets[t]--
                3 -> pontos[t] = 0
            }
            atualizarTela()
            true
        }
        menu.show()
    }

    private fun confirmarNovoJogo() {
        AlertDialog.Builder(this)
            .setTitle("Novo jogo")
            .setMessage("Zerar pontos e sets dos dois times?")
            .setPositiveButton("Sim") { _, _ ->
                pontos.fill(0)
                sets.fill(0)
                atualizarTela()
            }
            .setNegativeButton("Não", null)
            .show()
    }

    private fun atualizarTela() {
        for (t in 0..1) {
            placares[t].text = pontos[t].toString()
            setsTxt[t].text = "Sets: ${sets[t]}"
        }
        status.text = when {
            partidaEncerrada() -> {
                val vencedor = if (sets[0] > sets[1]) nomes[0] else nomes[1]
                "Fim de jogo: $vencedor venceu ${sets[0]} x ${sets[1]}"
            }
            sets[0] + sets[1] == 4 -> "5º set: vai até 15 pontos (diferença de 2)"
            else -> "Set ${sets[0] + sets[1] + 1}: vai até 25 pontos (diferença de 2)"
        }
    }
}
