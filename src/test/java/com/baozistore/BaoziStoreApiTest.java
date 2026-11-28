package com.baozistore;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

// Fluxo completo do CRUD em um banco H2 em memoria (nao mexe no arquivo ./data)
@SpringBootTest(properties = "spring.datasource.url=jdbc:h2:mem:teste")
@AutoConfigureMockMvc
class BaoziStoreApiTest {

    @Autowired
    MockMvc mvc;

    @Test
    void crudCompleto() throws Exception {
        mvc.perform(post("/clientes").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"nome\":\"Kevin5249515\",\"clienteDesde\":\"2026-11-28\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.clienteDesde").value("2026-11-28"));

        mvc.perform(post("/produtos").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"nome\":\"Baozi de Porco\",\"preco\":8.50,\"estoque\":true}"))
                .andExpect(status().isCreated());

        mvc.perform(post("/pedidos").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"clienteId\":1,\"produtoId\":1,\"quantidade\":12}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.clienteId").value(1))
                .andExpect(jsonPath("$.produtoId").value(1))
                .andExpect(jsonPath("$.cliente.nome").value("Kevin5249515"))
                .andExpect(jsonPath("$.produto.nome").value("Baozi de Porco"));

        // pedido com cliente inexistente e rejeitado
        mvc.perform(post("/pedidos").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"clienteId\":99,\"produtoId\":1,\"quantidade\":1}"))
                .andExpect(status().isBadRequest());

        // campos obrigatorios faltando devolvem 400, nao 500
        mvc.perform(post("/clientes").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"clienteDesde\":\"2026-11-28\"}"))
                .andExpect(status().isBadRequest());
        mvc.perform(post("/produtos").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"nome\":\"Baozi\",\"estoque\":true}"))
                .andExpect(status().isBadRequest());

        mvc.perform(get("/pedidos")).andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].cliente.nome").value("Kevin5249515"));
        mvc.perform(get("/clientes/1")).andExpect(status().isOk()).andExpect(jsonPath("$.nome").value("Kevin5249515"));
        mvc.perform(get("/clientes/99")).andExpect(status().isNotFound());

        // cliente com pedido nao pode ser apagado
        mvc.perform(delete("/clientes/1")).andExpect(status().isConflict());

        mvc.perform(delete("/pedidos/1")).andExpect(status().isNoContent());
        mvc.perform(get("/pedidos/1")).andExpect(status().isNotFound());
        mvc.perform(delete("/clientes/1")).andExpect(status().isNoContent());
        mvc.perform(delete("/produtos/1")).andExpect(status().isNoContent());
    }
}
