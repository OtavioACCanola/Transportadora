# Sistema de Pagamento de Fretes – **MVC + DAO + Swing (Edição EDU)**

> Edição didática alinhada às **Notas da UC05** (POO, estruturas de dados, algoritmos, UML), **mantendo 100% das regras de negócio** do projeto original. Abordamos **encapsulamento, herança, polimorfismo, abstração, interfaces, static/final, exceções**, além de exemplos de **pilha, fila, ordenação e busca** em uma aba de **Laboratório**. (Vide apostila anexada) 

## O que há de novo
- **Padrão Strategy** para cálculo de frete (`CalculadoraFrete`), mostrando **abstração + polimorfismo**.
- **Factory** para criação de veículos (`VeiculoFactory`).
- **Exceções de regra de negócio** (`RegraNegocioException`) tratadas nas Views com `JOptionPane`.
- **Aba “Laboratório”** com demonstrações interativas de **Pilha, Fila, BubbleSort, MergeSort, Busca Linear e Binária**.
- **UML (PlantUML)** incluído em `/uml`: `classes.puml`, `casos_uso.puml`, `sequencia_registrar_frete.puml`.

## Como abrir e executar (NetBeans)
**Mouse:** File → Open Project… → selecione `fretes-mvc-edu` → Open → Run.  
**Teclado:** Ctrl+Shift+O → selecione pasta do projeto → Enter → F6.

## Telas
- Transportadoras, Veículos, Motoristas, Vínculos, Rotas, Fretes, Relatórios **(iguais e compatíveis)**.
- **Laboratório**: rode exemplos de estruturas/algoritmos e veja a saída passo a passo.

## UML no NetBeans
Instale o plugin **PlantUML-NB** (Tools → Plugins) e abra os arquivos em `/uml`. Gere imagens se desejar. 

## Observação
Este projeto segue a mesma regra de negócio original. As novas camadas (Strategy/Factory/Exceções/Laboratório) são **educativas**, não alteram os fluxos funcionais.
