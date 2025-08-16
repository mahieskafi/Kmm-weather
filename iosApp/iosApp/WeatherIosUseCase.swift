// //
// // Created by mahdiyeh on 11.08.25.
// //
//
// import Foundation
// import shared
// import Combine
// import KMPNativeCoroutinesCombine
// import KMPNativeCoroutinesCore
//
//
// class WeatherIosUseCase {
//     private let repository: WeatherRepository
//
//     init(weatherRepository: WeatherRepository) {
//         self.repository = weatherRepository
//     }
//
//     func fetchWeather(city: String)  -> AnyPublisher<WeatherInfo, Error> {
//         let nativeSuspend = fetchWeather(city: city, repository: repository)
//             .asNativeSuspend()
//         return createFuture(for: nativeSuspend)
//             .eraseToAnyPublisher()
//     }
//
//     func fetchWeather(city: String, repository: WeatherRepository) -> NativeSuspend<WeatherInfo, Error, KotlinUnit>{
//         return repository.fetchWeather(city: city)
//             .map { $0 as! WeatherInfo }
//             .asNativeSuspend()
//     }
//
//     required init(repository: WeatherRepository) {
//         self.repository = repository
//     }
// }
