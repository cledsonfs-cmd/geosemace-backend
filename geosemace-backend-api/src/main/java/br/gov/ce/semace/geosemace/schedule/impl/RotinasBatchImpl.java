package br.gov.ce.semace.geosemace.schedule.impl;

import br.gov.ce.semace.geosemace.schedule.interfaces.RotinasBatch;
import lombok.RequiredArgsConstructor;
import lombok.extern.java.Log;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.stereotype.Component;


@EnableScheduling
@Component
@RequiredArgsConstructor
@Log
public class RotinasBatchImpl implements RotinasBatch {

    /*
    private final long SEGUNDO = 1000;
    private final long MINUTO = SEGUNDO * 60;
    private final long HORA = MINUTO * 60;
    @Scheduled(fixedRate = HORA * 3)
    */


    /*
     * ┌───────────── second (0-59)  ┌─────────────
     * │  ┌──────────── minute (0 - 59)  ┌─────────────
     * │  │ ┌─────────── hour (0 - 23)   ┌─────────────
     * │  │ │ ┌───────── day of the month (1 - 31) ┌─────────────│ │ │ │
     * │  │ │ │ ┌──────── month (1 - 12) (or JAN-DEC) ┌─────────────
     * │  │ │ │ │ ┌──── day of the week (0 - 7) or ( MON-SUN -- 0 or 7 is Sunday) ┌───────────── │ │ │
     * │  │ │ │ │ |
     * 0  0 7 * * *│
     * */

    /**
     * Meses: Todos
     * Dias: 10 até 20
     * Dias da Semana: Todos
     * Inicio: 7:00
     * Termino: 21:00
     * Obs: de 1 em 1 horas
     */
    // @Override
    // @Scheduled(cron = "0 0 7-21 * * *")
    // public void metodoTeste() {
    //     System.out.println("schedule");
    // }

}