package com.itb.inf2dm.pizzariad.model.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "Categoria")
public class Categoria {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        @Column(length = 100, nullable = false)
        private String nome;
        @Column(length = 50, nullable = true)
        private String descricao;
        private boolean codStatus;


        public String getDescricao() {
                return descricao;
        }

        public void setDescricao(String descricao) {
                this.descricao = descricao;
        }

        public boolean isCodStatus() {
                return codStatus;
        }

        public void setCodStatus(boolean codStatus) {
                this.codStatus = codStatus;
        }

        public String getNome() {
                return nome;
        }

        public void setNome(String nome) {
                this.nome = nome;
        }

        public Long getId() {
                return id;
        }

        public void setId(Long id) {
                this.id = id;
        }
}
