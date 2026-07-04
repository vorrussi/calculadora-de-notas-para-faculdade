import java.awt.Desktop;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

/// calculo de notas da faculdade feito por Guilherme
/// agora com interface: ao rodar, gera o HTML e abre no navegador
public class Main {

    public static void main(String[] args) throws IOException {

        String html = """
        <!DOCTYPE html>
        <html lang="pt-BR">
        <head>
        <meta charset="UTF-8">
        <title>Calculadora de notas da faculdade</title>
        <style>
          * { box-sizing: border-box; }
          body {
            font-family: Arial, Helvetica, sans-serif;
            background: #f4f3ee;
            margin: 0;
            padding: 40px 16px;
            display: flex;
            justify-content: center;
          }
          .card {
            background: #ffffff;
            border: 1px solid #dedad0;
            border-radius: 12px;
            padding: 28px 28px 32px;
            max-width: 460px;
            width: 100%;
          }
          .titulo {
            display: flex;
            align-items: center;
            gap: 8px;
            font-size: 18px;
            font-weight: 600;
            color: #222;
            margin-bottom: 20px;
          }
          .grid {
            display: grid;
            grid-template-columns: 1fr 1fr;
            gap: 14px 16px;
            margin-bottom: 22px;
          }
          label {
            display: block;
            font-size: 13px;
            color: #555;
            margin-bottom: 4px;
          }
          input[type="number"] {
            width: 100%;
            padding: 8px 10px;
            font-size: 15px;
            border: 1px solid #cfcabd;
            border-radius: 6px;
            background: #fafaf7;
          }
          input[type="number"]:focus {
            outline: none;
            border-color: #8a8a76;
          }
          .resultado {
            border-top: 1px solid #e5e1d6;
            padding-top: 16px;
            display: flex;
            align-items: center;
            justify-content: space-between;
            gap: 12px;
            flex-wrap: wrap;
          }
          .media-label {
            font-size: 13px;
            color: #555;
            margin: 0 0 2px;
          }
          .media-valor {
            font-size: 30px;
            font-weight: 700;
            margin: 0;
            font-family: "Courier New", monospace;
            color: #222;
          }
          .badge {
            font-size: 13px;
            font-weight: 600;
            padding: 6px 14px;
            border-radius: 20px;
            white-space: nowrap;
          }
          .badge.aprovado {
            background: #e2f0dc;
            color: #2f6b1f;
          }
          .badge.reprovado {
            background: #f7e0df;
            color: #a12d29;
          }
          .detalhe {
            font-size: 13px;
            color: #666;
            margin: 10px 0 0;
            width: 100%;
          }
          .rodape {
            font-size: 12px;
            color: #8a8a80;
            margin: 14px 4px 0;
            text-align: center;
            max-width: 460px;
          }
        </style>
        </head>
        <body>

        <div>
          <div class="card">
            <div class="titulo">Boletim final</div>

            <div class="grid">
              <div>
                <label for="ps">Prova final (PS) - peso 50%</label>
                <input type="number" id="ps" value="4" min="0" max="10" step="0.1">
              </div>
              <div>
                <label for="tcc">TCC - peso 30%</label>
                <input type="number" id="tcc" value="5" min="0" max="10" step="0.1">
              </div>
              <div>
                <label for="av1">AV1 - avaliacao 1</label>
                <input type="number" id="av1" value="10" min="0" max="10" step="0.1">
              </div>
              <div>
                <label for="av2">AV2 - avaliacao 2</label>
                <input type="number" id="av2" value="6" min="0" max="10" step="0.1">
              </div>
            </div>

            <div class="resultado">
              <div>
                <p class="media-label">Media final</p>
                <p class="media-valor" id="mediaOut">--</p>
              </div>
              <div class="badge" id="badge"></div>
              <p class="detalhe" id="detail"></p>
            </div>
          </div>

          <p class="rodape">
            Formula: PS x 0.5 + TCC x 0.3 + media(AV1, AV2) x 0.2.<br>
            Aprovado quando a media final passa de 6.
          </p>
        </div>

        <script>
          function calcular() {
            const ps  = parseFloat(document.getElementById('ps').value)  || 0;
            const tcc = parseFloat(document.getElementById('tcc').value) || 0;
            const av1 = parseFloat(document.getElementById('av1').value) || 0;
            const av2 = parseFloat(document.getElementById('av2').value) || 0;

            const media = ps * 0.5 + tcc * 0.3 + ((av1 + av2) / 2) * 0.2;
            const passou = media > 6;

            document.getElementById('mediaOut').textContent = media.toFixed(2);

            const badge = document.getElementById('badge');
            const detail = document.getElementById('detail');

            if (passou) {
              badge.textContent = 'Aprovado';
              badge.className = 'badge aprovado';
              detail.textContent = 'Media minima para passar: 6.00';
            } else {
              const faltam = 5 - media;
              badge.textContent = 'Reprovado';
              badge.className = 'badge reprovado';
              detail.textContent = 'Faltam ' + faltam.toFixed(2) + ' pontos (base 5), conforme o calculo original';
            }
          }

          ['ps', 'tcc', 'av1', 'av2'].forEach(function (id) {
            document.getElementById(id).addEventListener('input', calcular);
          });

          calcular();
        </script>

        </body>
        </html>
        """;

        // cria o arquivo HTML na mesma pasta onde o programa esta rodando
        File arquivo = new File("calculadora_notas.html");
        try (FileWriter escritor = new FileWriter(arquivo)) {
            escritor.write(html);
        }

        System.out.println("Interface gerada em: " + arquivo.getAbsolutePath());

        // abre o arquivo no navegador padrao
        if (Desktop.isDesktopSupported()) {
            Desktop.getDesktop().browse(arquivo.toURI());
        } else {
            System.out.println("Nao foi possivel abrir o navegador automaticamente. Abra o arquivo manualmente.");
        }
    }
}
