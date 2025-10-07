/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.principal;
import static com.mycompany.principal.FloydWarshall.INF;

/**
 *
 * @author Aluno
 */
public class Principal {

    public static void main(String[] args) {
        FloydWarshall a = new FloydWarshall();

        int[][] graph = {
            // a    b    c    e
            {  0,   3,   2,   6 },  // a
            {INF,  0, INF,   9 },  // b
            {INF, INF,  0,   9 },  // c
            {INF, INF, INF,  0 }   // e
        };

        a.floydWarshall(graph);
    }
}