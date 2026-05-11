import SwiftUI
import shared

struct ContentView: View {

    @State private var transactions:
    [String] = []

    var body: some View {

        NavigationView {

            VStack(spacing: 20) {

                Text("Payement iOS")

                .font(.largeTitle)

                .fontWeight(.bold)

                Button("Load Transactions") {

                    loadTransactions()
                }

                List(transactions, id: \.self) {

                    transaction in

                    Text(transaction)
                }
            }
            .padding()
        }
    }

    func loadTransactions() {

        let repository =
        TransactionRepository()

        repository.fetchTransactions {

            result,
            error in

            if let data =
            result as? [String] {

                self.transactions =
                data
            }
        }
    }
}