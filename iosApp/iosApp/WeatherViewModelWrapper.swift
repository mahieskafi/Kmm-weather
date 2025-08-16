// import Foundation
// import shared
// import Combine
// import KMPNativeCoroutinesCombine
//
// class WeatherViewModelWrapper: ObservableObject {
//     @Published var weather: WeatherInfo?
//     private let useCase: WeatherIosUseCase
//     private var cancellable: AnyCancellable?
//
//     init(useCase: WeatherIosUseCase) {
//         self.useCase = useCase
//     }
//
//     func fetchWeather(city: String) {
//         cancellable = useCase.fetchWeather(city: city)
//             .sink(receiveCompletion: { _ in },
//                   receiveValue: { [weak self] value in
//                       self?.weather = value as? WeatherInfo
//                   })
//     }
// }
