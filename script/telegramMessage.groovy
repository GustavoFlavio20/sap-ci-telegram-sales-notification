import com.sap.gateway.ip.core.customdev.util.Message
import groovy.util.XmlSlurper
import groovy.json.JsonBuilder
import java.text.SimpleDateFormat


Message processData(Message message){ 
    def body = message.getBody(String)
    def root = new XmlSlurper().parseText(body)

    // Data de Hoje 
    def formato = new SimpleDateFormat("yyyy-MM-dd")
    def dataHoje = formato.format(new Date())

    // Soma os valores do dia 
    def soma = 0.0 
    root.fatura.each { f -> 
        if (f.data.text() == dataHoje) {
            soma += f.valor.text().toBigDecimal()
        }
    }

    // Montar a mensagem de envio
    def textoFaturamento = soma.setScale(2, BigDecimal.ROUND_HALF_UP)
    def mensagem = "O faturamento total do dia ${dataHoje} é do valor de: " + textoFaturamento

    // Json para o telegram 

    def chat_id = "<CHAT_ID>"
    def json = [ chat_id: chat_id, text: mensagem ]

    // definir o Body como JSON 
    message.setBody(new JsonBuilder(json).toPrettyString())

    return message

}