import Foundation
import shared

class TransactionViewModel:
ObservableObject {

    @Published var transactions:
    [String] = []

    func fetchTransactions() {

        let repository =
        TransactionRepository()

        repository.fetchTransactions {

            result,
            error in

            DispatchQueue.main.async {

                if let list =
                result as? [String] {

                    self.transactions =
                    list
                }
            }
        }
    }
}